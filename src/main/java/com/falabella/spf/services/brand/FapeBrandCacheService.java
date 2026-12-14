package com.falabella.spf.services.brand;

import com.falabella.spf.dao.FapeBrandDAO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class FapeBrandCacheService {

    private static final Logger logger = LogManager.getLogger(FapeBrandCacheService.class);

    private final FapeBrandDAO repository;

    // Snapshot inmutable de cache actual
    private final AtomicReference<Map<String, String>> snapshotRef =
            new AtomicReference<>(Collections.emptyMap());

    // Métricas
    private volatile long lastRefreshTime = 0L;
    private volatile int lastLoadedCount = 0;
    private volatile boolean hasBeenRefreshed = false;

    @Autowired
    public FapeBrandCacheService(FapeBrandDAO repository) {
        this.repository = repository;
        // Carga diferida (lazy): la cache NO se carga al startup.
        // Se poblará en el primer evento FAPE que la necesite
        // (ver validateAndRefreshIfNeeded), evitando que otras BU
        // carguen una lista de marcas que no van a usar.
    }

    public String getCmarcaByXdesc(String xdesc) {
        if (xdesc == null || xdesc.trim().isEmpty()) {
            return xdesc;
        }

        String key = xdesc.trim();
        String cmarca = snapshotRef.get().get(key);
        // Si no hay match en cache, se deja la descripción obtenida como código final
        return cmarca != null ? cmarca : key;
    }

    public void validateAndRefreshIfNeeded() {
        if (!hasBeenRefreshed) {
            logger.info("Brand cache not loaded yet, loading on first FAPE event...");
            refreshCache();
        } else {
            logger.info("Brand cache already loaded, using current snapshot");
        }
    }

    /**
     * Refresco programado cada 24h. Solo actúa si la cache YA fue cargada
     * por un evento FAPE. Si aún no se ha usado (no llegó ningún evento FAPE),
     * no carga nada, respetando la estrategia de carga diferida.
     */
    @Scheduled(fixedDelay = 86400000) // 24h en milisegundos
    public void scheduledRefresh() {
        if (!hasBeenRefreshed) {
            logger.info("Skipping scheduled brand cache refresh: not loaded yet (no FAPE events received)");
            return;
        }
        refreshCache();
    }

    public void refreshCache() {
        long startTime = System.currentTimeMillis();
        try {
            logger.info("Starting brand cache refresh from prdmrcef...");

            Map<String, String> newData = repository.loadAllBrands("fape");
            if (newData == null || newData.isEmpty()) {
                logger.warn("NewData from BD is empty, keeping current cache");
                return;
            }

            // Merge: obtener snapshot actual + agregar/actualizar con datos nuevos
            Map<String, String> mergedCache = new HashMap<>(snapshotRef.get());
            mergedCache.putAll(newData); // Agrega lo nuevo, actualiza lo existente

            // Snapshot inmutable para proteger
            Map<String, String> newSnapshot = Collections.unmodifiableMap(mergedCache);

            // Swap atómico
            snapshotRef.set(newSnapshot);

            lastLoadedCount = newSnapshot.size();
            lastRefreshTime = System.currentTimeMillis();
            hasBeenRefreshed = true;

            long duration = System.currentTimeMillis() - startTime;
            logger.info("Brand cache refreshed successfully: {} total entries in {} ms",
                    lastLoadedCount, duration);

        } catch (Exception ex) {
            logger.error("Error during cache refresh: {}", ex.getMessage(), ex);
            logger.warn("Keeping previous cache snapshot due to refresh failure");
            // Sin swap: conserva snapshot anterior
        }
    }

    public void clear() {
        snapshotRef.set(Collections.emptyMap());
        lastLoadedCount = 0;
        hasBeenRefreshed = false;
        logger.info("Cache cleared");
    }

    // Getters para métricas e info

    public int getCacheSize() {
        return snapshotRef.get().size();
    }

    public long getLastRefreshTime() {
        return lastRefreshTime;
    }

    public int getLastLoadedCount() {
        return lastLoadedCount;
    }

    public boolean hasBeenRefreshed() {
        return hasBeenRefreshed;
    }

    public Map<String, String> getSnapshot() {
        return snapshotRef.get();
    }
}

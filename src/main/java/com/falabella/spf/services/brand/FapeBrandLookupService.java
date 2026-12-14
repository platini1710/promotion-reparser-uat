package com.falabella.spf.services.brand;

import org.springframework.stereotype.Service;

@Service
public class FapeBrandLookupService {

    private final FapeBrandCacheService cacheService;

    public FapeBrandLookupService(FapeBrandCacheService cacheService) {
        this.cacheService = cacheService;
    }

    public BrandLookupResult checkBrand(String xdesc) {
        String normalizedXdesc = xdesc == null ? "" : xdesc.trim();
        if (normalizedXdesc.isEmpty()) {
            return new BrandLookupResult("fape", normalizedXdesc, normalizedXdesc, false, true);
        }

        cacheService.validateAndRefreshIfNeeded();
        boolean fromCache = cacheService.getSnapshot().containsKey(normalizedXdesc);
        String cmarca = cacheService.getCmarcaByXdesc(normalizedXdesc);

        return new BrandLookupResult("fape", cmarca, normalizedXdesc, fromCache, true);
    }

    public void refreshCache() {
        cacheService.refreshCache();
    }

    public int getCacheSize() {
        return cacheService.getCacheSize();
    }
}


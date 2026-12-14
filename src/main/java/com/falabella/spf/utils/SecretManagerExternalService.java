package com.falabella.spf.utils;

import com.falabella.spf.beans.ObjectMapperBean;
import com.falabella.spf.beans.SecretManagerClient;
import com.falabella.spf.config.GCPConfig;
import com.falabella.spf.model.Country;
import com.fasterxml.jackson.core.type.TypeReference;
import org.apache.commons.collections4.map.PassiveExpiringMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import static java.util.Objects.nonNull;

@Service
public class SecretManagerExternalService {
    private static final String BEARER = "Bearer ";
    private final GCPConfig gcpConfig;
    private final ObjectMapperBean objectMapperBean;
    private final SecretManagerClient secretManager;

    private final PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<String, String> expirationPolicy = new PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<>(
            24, TimeUnit.HOURS);

    private final PassiveExpiringMap<String, String> catalogTokenCacheMap = new PassiveExpiringMap<>(expirationPolicy,
            new HashMap<>());
    private final PassiveExpiringMap<String, String> mapperTokenCacheMap = new PassiveExpiringMap<>(expirationPolicy,
            new HashMap<>());
    private final PassiveExpiringMap<String, String> commereTokenCacheMap = new PassiveExpiringMap<>(expirationPolicy,
            new HashMap<>());

    public SecretManagerExternalService(
            @Autowired GCPConfig gcpConfig,
            @Autowired ObjectMapperBean objectMapperBean,
            @Autowired SecretManagerClient secretManager) {
        this.gcpConfig = gcpConfig;
        this.objectMapperBean = objectMapperBean;
        this.secretManager = secretManager;
    }

    private String secret(String secretId) throws IllegalAccessException {
        return secretManager.get(gcpConfig.getProjectId(), secretId, "latest");
    }

    private String getToken(String tenant, PassiveExpiringMap<String, String> cacheMap, String secretId) throws Exception {
        String country = Country.findCountryByTenant(tenant);
        String authToken = cacheMap.get(country);

        if (nonNull(authToken)) {
            return authToken;
        }

        HashMap<String, String> networkTokenCacheMap = mapOf(secret(secretId));
        cacheMap.putAll(networkTokenCacheMap);
        return cacheMap.get(country);
    }

    public String getCatalogToken(String tenant) throws Exception {
        return getToken(tenant, catalogTokenCacheMap, gcpConfig.getCatalogTokenSecretId());
    }

    public String getMapperToken(String tenant) throws Exception {
        return getToken(tenant, mapperTokenCacheMap, gcpConfig.getMapperTokenSecretId());
    }

    public String getCommerceToken(String tenant) throws Exception {
        return getToken(tenant, commereTokenCacheMap, gcpConfig.getCommerceTokenSecretId());
    }

    public void invalidateToken(String tenant) {
        catalogTokenCacheMap.clear();
        mapperTokenCacheMap.clear();
        commereTokenCacheMap.clear();
    }

    private HashMap<String, String> mapOf(String payload) throws Exception {
        return objectMapperBean
                .getObjectMapper()
                .readValue(payload, new TypeReference<>() {
                });
    }

}

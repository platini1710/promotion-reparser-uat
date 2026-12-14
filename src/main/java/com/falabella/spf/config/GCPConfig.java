package com.falabella.spf.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
@Component
public class GCPConfig {

    @Value("${import.secrets.project-id}")
    private String projectId;
    @Value("${import.secrets.catalog-service-token-secret-id}")
    private String catalogTokenSecretId;
    @Value("${import.secrets.mapper-service-token-secret-id}")
    private String mapperTokenSecretId;
    @Value("${import.secrets.commerce-service-token-secret-id}")
    private String commerceTokenSecretId;

    public String getProjectId() {
        return projectId;
    }

    public String getCatalogTokenSecretId() {
        return catalogTokenSecretId;
    }

    public String getMapperTokenSecretId() {
        return mapperTokenSecretId;
    }

    public String getCommerceTokenSecretId() {
        return commerceTokenSecretId;
    }
}

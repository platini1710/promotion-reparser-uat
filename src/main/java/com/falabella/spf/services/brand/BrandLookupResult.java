package com.falabella.spf.services.brand;

public class BrandLookupResult {

    private final String bu;
    private final String brandCode;
    private final String brandDescription;
    private final boolean fromCache;
    private final boolean supportedBu;

    public BrandLookupResult(String bu, String brandCode, String brandDescription, boolean fromCache, boolean supportedBu) {
        this.bu = bu;
        this.brandCode = brandCode;
        this.brandDescription = brandDescription;
        this.fromCache = fromCache;
        this.supportedBu = supportedBu;
    }

    public String getBu() {
        return bu;
    }

    public String getBrandCode() {
        return brandCode;
    }

    public String getBrandDescription() {
        return brandDescription;
    }

    public boolean isFromCache() {
        return fromCache;
    }

    public boolean isSupportedBu() {
        return supportedBu;
    }
}


package com.falabella.spf.model;

import java.util.List;

import static java.util.Arrays.asList;

public enum Country {

    CL("CHILE", "CLP", asList("FACL", "SOCL", "TOCL")),
    PE("PERU", "PEN", asList("FAPE", "SOPE", "TOPE")),
    AR("ARGENTINA", "ARS", asList("FAAR", "SOAR", "TOAR")),
    CO("COLOMBIA", "COP", asList("FACO", "SOCO", "TOCO"));

    private final String countryName;
    private final String currency;
    private final List<String> tenantHeader;

    Country(String countryName, String currency, List<String> tenantHeader) {
        this.countryName = countryName;
        this.currency = currency;
        this.tenantHeader = tenantHeader;
    }

    public String getCountryName() {
        return countryName;
    }

    public String getCurrency() {
        return currency;
    }

    public List<String> getTenantHeader() {
        return tenantHeader;
    }

    public static String findCountryByTenant(String tenantHeader) {
        for (Country country : values()) {
            if (country.getTenantHeader().contains(tenantHeader)) {
                return country.getCountryName();
            }
        }
        return "";
    }
}

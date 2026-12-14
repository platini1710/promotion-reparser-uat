package com.falabella.spf.map;

public enum Seller {

    FALABELLA_CHILE("facl"),
    FALABELLA_PERU("fape"),
    SODIMAC_CHILE("socl"),
    SODIMAC_PERU("sope"),
    TOTTUS_CHILE("tocl"),
    TOTTUS_PERU("tope"),
    SODIMAC_COLOMBIA("soco"),
    FALABELLA_COLOMBIA("faco");

    private final String key;

    Seller(String key) {
        this.key = key;
    }

    public String key() {
        return key;
    }
}

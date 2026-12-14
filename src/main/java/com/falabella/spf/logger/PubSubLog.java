package com.falabella.spf.logger;

public class PubSubLog {
    private String promoId;
    private String panguiCode;
    private String panguiUserCode;
    private String commerce;
    private String country;
    private String seller;
    private String eventType;
    private String error;


    public PubSubLog(String promoId, String panguiCode, String panguiUserCode, String commerce, String country, String seller,
                     String eventType, String error) {
        this.promoId = promoId;
        this.panguiCode = panguiCode;
        this.panguiUserCode = panguiUserCode;
        this.commerce = commerce;
        this.country = country;
        this.seller = seller;
        this.eventType = eventType;
        this.error = error;
    }

    public String getError() {
        return error;
    }

    public String getPromoId() {
        return promoId;
    }

    public String getPanguiCode() {
        return panguiCode;
    }

    public String getPanguiUserCode() {
        return panguiUserCode;
    }

    public String getCommerce() {
        return commerce;
    }

    public String getCountry() {
        return country;
    }

    public String getSeller() {
        return seller;
    }
    
    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}

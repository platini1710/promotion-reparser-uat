package com.falabella.spf.services;

import java.util.List;

public class SellerSkuResponse {

    private String sellerProductId;
    private String platformProductId;
    private List<SellerSku> skus;
    private String sellerId;

    public String getSellerProductId() {
        return sellerProductId;
    }

    public void setSellerProductId(String sellerProductId) {
        this.sellerProductId = sellerProductId;
    }

    public String getPlatformProductId() {
        return platformProductId;
    }

    public void setPlatformProductId(String platformProductId) {
        this.platformProductId = platformProductId;
    }

    public List<SellerSku> getSkus() {
        return skus;
    }

    public void setSkus(List<SellerSku> skus) {
        this.skus = skus;
    }

    public String getSellerId() {
        return sellerId;
    }

    public void setSellerId(String sellerId) {
        this.sellerId = sellerId;
    }
}

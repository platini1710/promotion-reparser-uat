package com.falabella.spf.services;

import java.util.List;

public class SellerBrandResponse {

    private List<String> sellerBrandId;
    private String platformBrandId;
    private String sellerChannel;

    public List<String> getSellerBrandId() {
        return sellerBrandId;
    }

    public void setSellerBrandId(List<String> sellerBrandId) {
        this.sellerBrandId = sellerBrandId;
    }

    public String getPlatformBrandId() {
        return platformBrandId;
    }

    public void setPlatformBrandId(String platformBrandId) {
        this.platformBrandId = platformBrandId;
    }

    public String getSellerChannel() {
        return sellerChannel;
    }

    public void setSellerChannel(String sellerChannel) {
        this.sellerChannel = sellerChannel;
    }
}

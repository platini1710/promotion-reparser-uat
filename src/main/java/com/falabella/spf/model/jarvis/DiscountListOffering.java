package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;

public class DiscountListOffering {
   
    @JsonProperty("id")
    private String id;

    @JsonProperty("tenant")
    private String tenant;

    @JsonProperty("discountListId")
    private String discountListId;

    @JsonProperty("offeringId")
    private String offeringId;

    @JsonProperty("discountValue")
    private String discountValue;

    @JsonProperty("createdAt")
    private String createdAt;

    @JsonProperty("updatedAt")
    private String updatedAt;

    @JsonProperty("createdBy")
    private String createdBy;

    @JsonProperty("updatedBy")
    private String updatedBy;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTenant() {
        return tenant;
    }

    public void setTenant(String tenant) {
        this.tenant = tenant;
    }

    public String getDiscountListId() {
        return discountListId;
    }

    public void setDiscountListId(String discountListId) {
        this.discountListId = discountListId;
    }

    public String getOfferingId() {
        return offeringId;
    }

    public void setOfferingId(String offeringId) {
        this.offeringId = offeringId;
    }

    public String getDiscountValue() {
        return discountValue;
    }

    public void setDiscountValue(String discountValue) {
        this.discountValue = discountValue;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(String updatedBy) {
        this.updatedBy = updatedBy;
    }

    @Override
    public String toString() {
        return "Discount{" +
                "id='" + id + '\'' +
                ", tenant='" + tenant + '\'' +
                ", discountListId='" + discountListId + '\'' +
                ", offeringId='" + offeringId + '\'' +
                ", discountValue='" + discountValue + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                ", createdBy='" + createdBy + '\'' +
                ", updatedBy='" + updatedBy + '\'' +
                '}';
    }
}

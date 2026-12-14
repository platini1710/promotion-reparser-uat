package com.falabella.spf.model.jarvis;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DiscountList {
    @JsonProperty("id")
    private String id = null;

    @JsonProperty("tenant")
    private String tenant = null;

    @JsonProperty("panguiCode")
    private String panguiCode = null;

    @JsonProperty("name")
    private String name = null;

    @JsonProperty("discountType")
    private String discountType = null;

    @JsonProperty("createdAt")
    private Date createdAt = null;

    @JsonProperty("updatedAt")
    private Date updatedAt = null;

    @JsonProperty("createdBy")
    private String createdBy = null;

    @JsonProperty("updatedBy")
    private String updatedBy = null;

    @JsonProperty("creationMethod")
    private String creationMethod = null;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPanguiCode() {
        return panguiCode;
    }

    public void setPanguiCode(String panguiCode) {
        this.panguiCode = panguiCode;
    }

    public String getDiscountType() {
        return discountType;
    }

    public void setDiscountType(String discountType) {
        this.discountType = discountType;
    }

    public String getCreationMethod() {
        return creationMethod;
    }

    public void setCreationMethod(String creationMethod) {
        this.creationMethod = creationMethod;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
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

}

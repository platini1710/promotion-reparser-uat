package com.falabella.spf.model.jarvis;

public class PanguiCodes {

    private String panguiCode;
    private String panguiUserCode;
    private String state = "PUBLISHED";
    private String description;

    public PanguiCodes(String panguiCode, String panguiUserCode, String name, String description) {
        this.panguiCode = panguiCode;
        this.panguiUserCode = panguiUserCode;
        this.description = panguiUserCode + "::" + (description == null || description.isBlank() ? name : description);
        this.state = "PUBLISHED";
    }

    public String getPanguiCode() {
        return panguiCode;
    }

    public void setPanguiCode(String panguiCode) {
        this.panguiCode = panguiCode;
    }

    public String getPanguiUserCode() {
        return panguiUserCode;
    }

    public void setPanguiUserCode(String panguiUserCode) {
        this.panguiUserCode = panguiUserCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String panguiUserCode) {
        this.state = state;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String panguiCode) {
        this.description = description;
    }
}

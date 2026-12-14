package com.falabella.spf.model;

public class SPFDiscountListMap {
    private String jarvisId;
    private String listCorr;
    private String dlistCod;
    private String dlistVal;


    public SPFDiscountListMap(String panguiCode, String dlistCod, String dlistVal){
            this.listCorr = panguiCode;
            this.dlistCod = dlistCod;
            this.dlistVal = dlistVal;
    }

    public String getJarvisId() {
        return jarvisId;
    }

    public void setJarvisId(String jarvisId) {
        this.jarvisId = jarvisId;
    }

    public String getListCorr() {
        return listCorr;
    }

    public void setListCorr(String listCorr) {
        this.listCorr = listCorr;
    }

    public String getDlistCod() {
        return dlistCod;
    }

    public void setDlistCod(String dlistCod) {
        this.dlistCod = dlistCod;
    }

    public String getDlistVal() {
        return dlistVal;
    }

    public void setDlistVal(String dlistVal) {
        this.dlistVal = dlistVal;
    }
}
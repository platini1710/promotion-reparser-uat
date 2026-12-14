package com.falabella.spf.model;


public class SPFPromLim {


    private String prmcode;
    private String plmtipgeo;
    private String plmtiptmp;
    private String plmtipben;
    private String plmmaxper;
    private String plmmaxtot;
    private String plmtipident;
    private String plmmaxtra;
    private String plmvariab;

    public SPFPromLim() {
    }

    public SPFPromLim(String prmcode, String plmtipgeo, String plmtiptmp,
                      String plmtipben, String plmmaxper, String plmmaxtot,
                      String plmtipident, String plmmaxtra, String plmvariab) {
        this.prmcode = prmcode;
        this.plmtipgeo = plmtipgeo;
        this.plmtiptmp = plmtiptmp;
        this.plmtipben = plmtipben;
        this.plmmaxper = plmmaxper;
        this.plmmaxtot = plmmaxtot;
        this.plmtipident = plmtipident;
        this.plmmaxtra = plmmaxtra;
        this.plmvariab = plmvariab;
    }

    public String getPrmcode() {
        return prmcode;
    }

    public void setPrmcode(String prmcode) {
        this.prmcode = prmcode;
    }

    public String getPlmtipgeo() {
        return plmtipgeo;
    }

    public void setPlmtipgeo(String plmtipgeo) {
        this.plmtipgeo = plmtipgeo;
    }

    public String getPlmtiptmp() {
        return plmtiptmp;
    }

    public void setPlmtiptmp(String plmtiptmp) {
        this.plmtiptmp = plmtiptmp;
    }

    public String getPlmtipben() {
        return plmtipben;
    }

    public void setPlmtipben(String plmtipben) {
        this.plmtipben = plmtipben;
    }

    public String getPlmmaxper() {
        return plmmaxper;
    }

    public void setPlmmaxper(String plmmaxper) {
        this.plmmaxper = plmmaxper;
    }

    public String getPlmmaxtot() {
        return plmmaxtot;
    }

    public void setPlmmaxtot(String plmmaxtot) {
        this.plmmaxtot = plmmaxtot;
    }

    public String getPlmtipident() {
        return plmtipident;
    }

    public void setPlmtipident(String plmtipident) {
        this.plmtipident = plmtipident;
    }

    public String getPlmmaxtra() {
        return plmmaxtra;
    }

    public void setPlmmaxtra(String plmmaxtra) {
        this.plmmaxtra = plmmaxtra;
    }

    public String getPlmvariab() {
        return plmvariab;
    }

    public void setPlmvariab(String plmvariab) {
        this.plmvariab = plmvariab;
    }

}
package com.falabella.spf.model;

import java.sql.Time;
import java.util.Date;

public class SPFHorario {
    private String prmcode;
    private String dhorcorr;
    private String dhortipo;
    private String dhorper;
    private String dhordia;
    private Date dhordesde;
    private Date dhorhasta;

    public SPFHorario(String pPrmcode, String pDhorcorr, String pDhortipo, String pDhorper, String pDhordia, Time pDhordesde, Time pDhorhasta) {
        prmcode = pPrmcode;
        dhorcorr = pDhorcorr;
        dhortipo = pDhortipo;
        dhorper = pDhorper;
        dhordia = pDhordia;
        dhordesde = pDhordesde;
        dhorhasta = pDhorhasta;
    }

    public SPFHorario() {
        prmcode = "";
        dhorcorr = "";
        dhortipo = "";
        dhorper = "";
        dhordia = "";
        dhordesde = null;
        dhorhasta = null;
    }

    public String getPrmcode() {
        return prmcode;
    }

    public String getDhorcorr() {
        return dhorcorr;
    }

    public String getDhortipo() {
        return dhortipo;
    }

    public String getDhorper() {
        return dhorper;
    }

    public String getDhordia() {
        return dhordia;
    }

    public Date getDhordesde() {
        return dhordesde;
    }

    public Date getDhorhasta() {
        return dhorhasta;
    }


    public void setPrmcode(String pPrmcode) {
        prmcode = pPrmcode;
    }

    public void setDhorcorr(String pDhorcorr) {
        dhorcorr = pDhorcorr;
    }

    public void setDhortipo(String pDhortipo) {
        dhortipo = pDhortipo;
    }

    public void setDhorper(String pDhorper) {
        dhorper = pDhorper;
    }

    public void setDhordia(String pDhordia) {
        dhordia = pDhordia;
    }

    public void setDhordesde(Date pDhordesde) {
        dhordesde = pDhordesde;
    }

    public void setDhorhasta(Date pDhorhasta) {
        dhorhasta = pDhorhasta;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("SPFHorario{");
        sb.append("prmcode='").append(prmcode).append('\'');
        sb.append(", dhorcorr='").append(dhorcorr).append('\'');
        sb.append(", dhortipo='").append(dhortipo).append('\'');
        sb.append(", dhorper='").append(dhorper).append('\'');
        sb.append(", dhordia='").append(dhordia).append('\'');
        sb.append(", dhordesde=").append(dhordesde);
        sb.append(", dhorhasta=").append(dhorhasta);
        sb.append('}');
        return sb.toString();
    }
}
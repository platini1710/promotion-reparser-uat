package com.falabella.spf.model;

import java.util.Date;

public class SPFCampania {

    private String campcode;
    private String campnomb;
    private String campdesc;
    private String camptipo;
    private Date campfdesde;
    private Date campfhasta;
    private String uacode;
    private String camppadre;
    private String camptipdur;

    public SPFCampania() {
        campcode = "";
        campnomb = "";
        camptipo = "";
        campfdesde = null;
        campfhasta = null;
        uacode = "";
        camppadre = "";
        camptipdur = "";
    }

    public SPFCampania(String pCampcode, String pCampnomb, String pCampdesc, String pCamptipo, Date pCampfdesde, Date pCampfhasta, String uacode) {
        campcode = pCampcode;
        campnomb = pCampnomb;
        campdesc = pCampdesc;
        camptipo = pCamptipo;
        campfdesde = pCampfdesde;
        campfhasta = pCampfhasta;
        this.uacode = uacode;
        camppadre = "";
        camptipdur = "";
    }

    public SPFCampania(String pCampcode, String pCampnomb, String pCampdesc, String pCamptipo, Date pCampfdesde, Date pCampfhasta, String uacode, String pCamppadre, String pCamptipdur) {
        campcode = pCampcode;
        campnomb = pCampnomb;
        campdesc = pCampdesc;
        camptipo = pCamptipo;
        campfdesde = pCampfdesde;
        campfhasta = pCampfhasta;
        this.uacode = uacode;
        camppadre = pCamppadre;
        camptipdur = pCamptipdur;
    }

    public String getCampcode() {
        return campcode;
    }

    public String getCampnomb() {
        return campnomb;
    }

    public String getCamptipo() {
        return camptipo;
    }

    public Date getCampfdesde() {
        return campfdesde;
    }

    public Date getCampfhasta() {
        return campfhasta;
    }


    public void setCampcode(String pCampcode) {
        campcode = pCampcode;
    }

    public void setCampnomb(String pCampnomb) {
        campnomb = pCampnomb;
    }

    public void setCamptipo(String pCamptipo) {
        camptipo = pCamptipo;
    }

    public void setCampfdesde(Date pCampfdesde) {
        campfdesde = pCampfdesde;
    }

    public void setCampfhasta(Date pCampfhasta) {
        campfhasta = pCampfhasta;
    }

    /**
     * @return Returns the campdesc.
     */
    public String getCampdesc() {
        return campdesc;
    }

    /**
     * @param campdesc The campdesc to set.
     */
    public void setCampdesc(String campdesc) {
        this.campdesc = campdesc;
    }


    /**
     * @return Returns the uacode.
     */
    public String getUacode() {
        return uacode;
    }

    /**
     * @param uacode The uacode to set.
     */
    public void setUacode(String uacode) {
        this.uacode = uacode;
    }

    public String getCamppadre() {
        return camppadre;
    }

    public void setCamppadre(String camppadre) {
        this.camppadre = camppadre;
    }

    public String getCamptipdur() {
        return camptipdur;
    }

    public void setCamptipdur(String camptipdur) {
        this.camptipdur = camptipdur;
    }
}

/*
 * Created on Jul 6, 2004
 *
 * To change the template for this generated file go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
package com.falabella.spf.model;

/**
 * @author Owner
 * <p>
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
public class SPFValidacionSql {

    private String valcode;
    private String codscode;
    private String codsdesc;
    private String codsql;
    private String codfilter;
    private String codidconection;
    private String codchkcode;
    private String codvalupa;

    public SPFValidacionSql(String pValcode, String pCodscode, String pCodsdesc, String pCodsql, String pCodfilter, String pCodidconection, String pCodchkcode, String pCodvalupa) {
        valcode = pValcode;
        codscode = pCodscode;
        codsdesc = pCodsdesc;
        codsql = pCodsql;
        codfilter = pCodfilter;
        codidconection = pCodidconection;
        codchkcode = pCodchkcode;
        codvalupa = pCodvalupa;
    }

    public SPFValidacionSql() {
        valcode = "";
        codscode = "";
        codsdesc = "";
        codsql = "";
        codfilter = "";
        codidconection = "";
        codchkcode = "";
        codvalupa = "";
    }

    public String getValcode() {
        return valcode;
    }

    public String getCodscode() {
        return codscode;
    }

    public String getCodvalupa() {
        return codvalupa;
    }

    public void setCodvalupa(String codvalupa) {
        this.codvalupa = codvalupa;
    }

    public String getCodsdesc() {
        return codsdesc;
    }

    public String getCodsql() {
        return codsql;
    }

    public String getCodfilter() {
        return codfilter;
    }


    public void setValcode(String pValcode) {
        valcode = pValcode;
    }

    public void setCodscode(String pCodscode) {
        codscode = pCodscode;
    }

    public void setCodsdesc(String pCodsdesc) {
        codsdesc = pCodsdesc;
    }

    public void setCodsql(String pCodsql) {
        codsql = pCodsql;
    }

    public void setCodfilter(String pCodfilter) {
        codfilter = pCodfilter;
    }

    /**
     * @return Returns the codidconection.
     */
    public String getCodidconection() {
        return codidconection;
    }

    /**
     * @param codidconection The codidconection to set.
     */
    public void setCodidconection(String codidconection) {
        this.codidconection = codidconection;
    }


    /**
     * @return Returns the codchkcode.
     */
    public String getCodchkcode() {
        return codchkcode;
    }

    /**
     * @param codchkcode The codchkcode to set.
     */
    public void setCodchkcode(String codchkcode) {
        this.codchkcode = codchkcode;
    }
}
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
public class SPFValidacionAlfaLargo {

    private String valcode;
    private String codlcode;
    private String codlnomb;

    public SPFValidacionAlfaLargo(String pValcode, String pcodlcode, String pcodlnomb) {
        valcode = pValcode;
        codlcode = pcodlcode;
        codlnomb = pcodlnomb;
    }

    public SPFValidacionAlfaLargo() {
        valcode = "";
        codlcode = "";
        codlnomb = "";
    }

    public String getValcode() {
        return valcode;
    }

    public String getCodlcode() {
        return codlcode;
    }

    public String getCodlnomb() {
        return codlnomb;
    }

    public void setValcode(String pValcode) {
        valcode = pValcode;
    }

    public void setCodlcode(String pcodlcode) {
        codlcode = pcodlcode;
    }

    public void setCodlnomb(String pcodlnomb) {
        codlnomb = pcodlnomb;
    }


}
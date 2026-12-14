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
public class SPFValidacionAlfaMediano {

    private String valcode;
    private String codacode;
    private String codanomb;

    public SPFValidacionAlfaMediano(String pValcode, String pcodacode, String pcodanomb) {
        valcode = pValcode;
        codacode = pcodacode;
        codanomb = pcodanomb;
    }

    public SPFValidacionAlfaMediano() {
        valcode = "";
        codacode = "";
        codanomb = "";
    }

    public String getValcode() {
        return valcode;
    }

    public String getCodacode() {
        return codacode;
    }

    public String getCodanomb() {
        return codanomb;
    }

    public void setValcode(String pValcode) {
        valcode = pValcode;
    }

    public void setCodacode(String pcodacode) {
        codacode = pcodacode;
    }

    public void setCodanomb(String pcodanomb) {
        codanomb = pcodanomb;
    }


}
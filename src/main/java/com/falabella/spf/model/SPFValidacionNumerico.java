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
public class SPFValidacionNumerico {

    private String valcode;
    private String codncode;
    private String codnnomb;

    public SPFValidacionNumerico(String pValcode, String pCodncode, String pCodnnomb) {
        valcode = pValcode;
        codncode = pCodncode;
        codnnomb = pCodnnomb;
    }

    public SPFValidacionNumerico() {
        valcode = "";
        codncode = "";
        codnnomb = "";
    }

    public String getValcode() {
        return valcode;
    }

    public String getCodncode() {
        return codncode;
    }

    public String getCodnnomb() {
        return codnnomb;
    }

    public void setValcode(String pValcode) {
        valcode = pValcode;
    }

    public void setCodncode(String pCodncode) {
        codncode = pCodncode;
    }

    public void setCodnnomb(String pCodnnomb) {
        codnnomb = pCodnnomb;
    }
}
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
public class SPFValidacion {

    private String valcode;
    private String valnomb;
    private String valtipo;
    private String valmodusu;
    private String valorden;

    public static final String VALIDACION_TIPO_NUMERICA = "N";
    public static final String VALIDACION_TIPO_ALFA_CORTA = "C";
    public static final String VALIDACION_TIPO_ALFA_MEDIANA = "M";
    public static final String VALIDACION_TIPO_ALFA_LARGA = "L";
    public static final String VALIDACION_TIPO_SQL = "S";
    public static final String VALIDACION_TIPO_EXTERNA = "X";
    public static final String VALIDACION_TIPO_WS = "W";

//	N Numerico   -------------> usaremso este si el codigo es numerico
//	C alfa corto
//	M alfa mediano
//	L alfa largo    --------------> usarenos este si el codigo es alfa
//	S sql
//	W  

    public SPFValidacion(String pValcode, String pValnomb, String pValtipo, String pValmodusu, String pValorden) {
        valcode = pValcode;
        valnomb = pValnomb;
        valtipo = pValtipo;
        valmodusu = pValmodusu;
        valorden = pValorden;
    }

    public SPFValidacion() {
        valcode = "";
        valnomb = "";
        valtipo = "";
        valmodusu = "";
        valorden = "";
    }

    public String getValcode() {
        return valcode;
    }

    public String getValnomb() {
        return valnomb;
    }

    public String getValtipo() {
        return valtipo;
    }

    public String getValmodusu() {
        return valmodusu;
    }

    public String getValorden() {
        return valorden;
    }


    public void setValcode(String pValcode) {
        valcode = pValcode;
    }

    public void setValnomb(String pValnomb) {
        valnomb = pValnomb;
    }

    public void setValtipo(String pValtipo) {
        valtipo = pValtipo;
    }

    public void setValmodusu(String pValmodusu) {
        valmodusu = pValmodusu;
    }

    public void setValorden(String pValorden) {
        valorden = pValorden;
    }

}

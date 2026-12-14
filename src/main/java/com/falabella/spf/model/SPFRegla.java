package com.falabella.spf.model;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Owner
 * <p>
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
public class SPFRegla {

    public static final String REGLA_CONDICION = "C";
    public static final String REGLA_BENEFICIO = "B";

    private String prmcode;
    private String regcorr;
    private String regtipo;
    private String regopcion;
    private String reglogic;
    private String regpareini;
    private String acccode;
    private String regparefin;
    private String accdisplay;
    private boolean cumple;
    private List<SPFCondicionAccion> condiciones;

    public SPFRegla() {
        prmcode = "";
        regcorr = "";
        regtipo = "";
        regopcion = "0";
        reglogic = "";
        regpareini = "0";
        acccode = "";
        regparefin = "0";
        accdisplay = "";
        cumple = false;
        condiciones = new ArrayList<SPFCondicionAccion>();
    }

    public SPFRegla(String acccode, String regtipo) {
        prmcode = "";
        regcorr = "";
        this.regtipo = regtipo;
        regopcion = "0";
        reglogic = "";
        regpareini = "0";
        this.acccode = acccode;
        regparefin = "0";
        accdisplay = "";
        cumple = false;
        condiciones = new ArrayList<SPFCondicionAccion>();
    }

    public SPFRegla(String pPrmcode, String pRegcorr, String pRegtipo,
                    String pRegopcion, String pReglogic, String pRegpareini, String pAcccode,
                    String pRegparefin) {
        prmcode = pPrmcode;
        regcorr = pRegcorr;
        regtipo = pRegtipo;
        regopcion = pRegopcion;
        reglogic = pReglogic;
        regpareini = pRegpareini;
        acccode = pAcccode;
        accdisplay = "";
        regparefin = pRegparefin;
        cumple = false;
        condiciones = new ArrayList<SPFCondicionAccion>();
    }

    public SPFRegla(String pPrmcode, String pRegcorr, String pRegtipo,
                    String pRegopcion, String pReglogic, String pRegpareini, String pAcccode,
                    String pAccdisplay, String pRegparefin) {
        prmcode = pPrmcode;
        regcorr = pRegcorr;
        regtipo = pRegtipo;
        regopcion = pRegopcion;
        reglogic = pReglogic;
        regpareini = pRegpareini;
        acccode = pAcccode;
        accdisplay = pAccdisplay;
        regparefin = pRegparefin;
        cumple = false;
        condiciones = new ArrayList<SPFCondicionAccion>();
    }

    public String getPrmcode() {
        return prmcode;
    }

    public String getRegcorr() {
        return regcorr;
    }

    public String getRegtipo() {
        return regtipo;
    }

    public String getRegopcion() {
        return regopcion;
    }

    public String getReglogic() {
        return reglogic;
    }

    public String getRegpareini() {
        return regpareini;
    }

    public String getAcccode() {
        return acccode;
    }

    public String getRegparefin() {
        return regparefin;
    }

    public void setPrmcode(String pPrmcode) {
        prmcode = pPrmcode;
    }

    public void setRegcorr(String pRegcorr) {
        regcorr = pRegcorr;
    }

    public void setRegtipo(String pRegtipo) {
        regtipo = pRegtipo;
    }

    public void setRegopcion(String pRegopcion) {
        regopcion = pRegopcion;
    }

    public void setReglogic(String pReglogic) {
        reglogic = pReglogic;
    }

    public void setRegpareini(String pRegpareini) {
        regpareini = pRegpareini;
    }

    public void setAcccode(String pAcccode) {
        acccode = pAcccode;
    }

    public void setRegparefin(String pRegparefin) {
        regparefin = pRegparefin;
    }


    public String getAccdisplay() {
        return accdisplay;
    }

    public void setAccdisplay(String string) {
        accdisplay = string;
    }


    public boolean isCumple() {
        return cumple;
    }


    public void setCumple(boolean cumple) {
        this.cumple = cumple;
    }

    public List<SPFCondicionAccion> getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(List<SPFCondicionAccion> condiciones) {
        this.condiciones = condiciones;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("SPFRegla{");
        sb.append("prmcode='").append(prmcode).append('\'');
        sb.append(", regcorr='").append(regcorr).append('\'');
        sb.append(", regtipo='").append(regtipo).append('\'');
        sb.append(", regopcion='").append(regopcion).append('\'');
        sb.append(", reglogic='").append(reglogic).append('\'');
        sb.append(", regpareini='").append(regpareini).append('\'');
        sb.append(", acccode='").append(acccode).append('\'');
        sb.append(", regparefin='").append(regparefin).append('\'');
        sb.append(", accdisplay='").append(accdisplay).append('\'');
        sb.append(", cumple=").append(cumple);
        sb.append(", condiciones=").append(condiciones);
        sb.append('}');
        return sb.toString();
    }
}
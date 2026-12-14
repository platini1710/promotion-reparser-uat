package com.falabella.spf.model;

public class SPFCondicionAccion {
    private String prmcode;
    private String regcorr;
    private String condcorr;
    private String condlogic;
    private String condpareini;
    private String condtipvar;
    private String condvariab;
    private String atrdisplay;
    private String condoper;
    private String condtipval;
    private String condvalor;
    private String condvaldesc;
    private String condparefin;
    private boolean cumple;
    private SPFListaAsociada lista;

    public SPFCondicionAccion() {
        prmcode = "";
        regcorr = "";
        condcorr = "";
        condlogic = "";
        condpareini = "0";
        condtipvar = "";
        condvariab = "";
        atrdisplay = "";
        condoper = "";
        condtipval = "";
        condvalor = "";
        condvaldesc = "";
        condparefin = "0";
        cumple = false;
        lista = null;
    }


    public SPFCondicionAccion(String prmcode, String regcorr, String condcorr, String condvalor, String condoper, String condvaldesc) {
        this.prmcode = prmcode;
        this.regcorr = regcorr;
        this.condcorr = condcorr;
        this.condvalor = condvalor;
        this.condoper = condoper;
        this.condvaldesc = condvaldesc;
        this.lista = null;
    }

    public SPFCondicionAccion(String pPrmcode, String pRegcorr, String pCondcorr,
                              String pCondlogic, String pCondpareini, String pCondtipvar, String pCondvariab, String patrdisplay, String pCondoper,
                              String pCondtipval, String pCondvalor, String pCondvaldesc, String pCondparefin) {
        prmcode = pPrmcode;
        regcorr = pRegcorr;
        condcorr = pCondcorr;
        condlogic = pCondlogic;
        condpareini = pCondpareini;
        condtipvar = pCondtipvar;
        condvariab = pCondvariab;
        atrdisplay = patrdisplay;
        condoper = pCondoper;
        condtipval = pCondtipval;
        condvalor = pCondvalor;
        condvaldesc = pCondvaldesc;
        condparefin = pCondparefin;
        cumple = false;
        lista = null;
    }

    public String getPrmcode() {
        return prmcode;
    }

    public String getRegcorr() {
        return regcorr;
    }

    public String getCondcorr() {
        return condcorr;
    }

    public String getCondlogic() {
        return condlogic;
    }

    public String getCondpareini() {

        if (condpareini == null)
            return "0";


        return condpareini;
    }

    public String getCondtipvar() {
        return condtipvar;
    }

    public String getCondvariab() {
        return condvariab;
    }

    public String getCondoper() {
        return condoper;
    }

    public String getCondtipval() {
        return condtipval;
    }

    public String getCondvalor() {
        return condvalor;
    }

    public String getCondvaldesc() {
        return condvaldesc;
    }

    public String getCondparefin() {
        if (condparefin == null)
            return "0";
        return condparefin;
    }

    public void setPrmcode(String pPrmcode) {
        prmcode = pPrmcode;
    }

    public void setRegcorr(String pRegcorr) {
        regcorr = pRegcorr;
    }

    public void setCondcorr(String pCondcorr) {
        condcorr = pCondcorr;
    }

    public void setCondlogic(String pCondlogic) {
        condlogic = pCondlogic;
    }

    public void setCondpareini(String pCondpareini) {
        condpareini = pCondpareini;
    }

    public void setCondvariab(String pCondvariab) {
        condvariab = pCondvariab;
    }

    public void setCondtipvar(String pCondtipvar) {
        condvariab = pCondtipvar;
    }

    public void setCondoper(String pCondoper) {
        condoper = pCondoper;
    }

    public void setCondtipval(String pCondtipval) {
        condtipval = pCondtipval;
    }

    public void setCondvalor(String pCondvalor) {
        condvalor = pCondvalor;
    }

    public void setCondvaldesc(String pCondvaldesc) {
        condvaldesc = pCondvaldesc;
    }

    public void setCondparefin(String pCondparefin) {
        condparefin = pCondparefin;
    }

    /**
     * @return
     */
    public String getatrdisplay() {
        return atrdisplay;
    }

    /**
     * @param string
     */
    public void setatrdisplay(String string) {
        atrdisplay = string;
    }

    public boolean getCumple() {
        return cumple;
    }

    public void setCumple(boolean cumple) {
        this.cumple = cumple;
    }

    public SPFListaAsociada getLista() {
        return lista;
    }

    public void setLista(SPFListaAsociada lista) {
        this.lista = lista;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("SPFCondicionAccion{");
        sb.append("prmcode='").append(prmcode).append('\'');
        sb.append(", regcorr='").append(regcorr).append('\'');
        sb.append(", condcorr='").append(condcorr).append('\'');
        sb.append(", condlogic='").append(condlogic).append('\'');
        sb.append(", condpareini='").append(condpareini).append('\'');
        sb.append(", condtipvar='").append(condtipvar).append('\'');
        sb.append(", condvariab='").append(condvariab).append('\'');
        sb.append(", atrdisplay='").append(atrdisplay).append('\'');
        sb.append(", condoper='").append(condoper).append('\'');
        sb.append(", condtipval='").append(condtipval).append('\'');
        sb.append(", condvalor='").append(condvalor).append('\'');
        sb.append(", condvaldesc='").append(condvaldesc).append('\'');
        sb.append(", condparefin='").append(condparefin).append('\'');
        sb.append(", cumple=").append(cumple);
        sb.append(", lista=").append(lista);
        sb.append('}');
        return sb.toString();
    }
}
package com.falabella.spf.model;


import java.util.ArrayList;
import java.util.Collection;

public class SPFListaAsociada {
    private String prmcode;
    private String regcorr;
    private String condcorr;
    private Collection codigos;
    private Collection descripcion;

    public SPFListaAsociada() {
        codigos = new ArrayList();
        descripcion = new ArrayList();
    }

    /**
     * @return
     */
    public Collection getCodigos() {
        return codigos;
    }

    /**
     * @return
     */
    public String getCondcorr() {
        return condcorr;
    }

    /**
     * @return
     */
    public Collection getDescripcion() {
        return descripcion;
    }

    /**
     * @return
     */
    public String getPrmcode() {
        return prmcode;
    }

    /**
     * @return
     */
    public String getRegcorr() {
        return regcorr;
    }

    /**
     * @param collection
     */
    public void setCodigos(Collection collection) {
        codigos = collection;
    }

    /**
     * @param string
     */
    public void setCondcorr(String string) {
        condcorr = string;
    }

    /**
     * @param collection
     */
    public void setDescripcion(Collection collection) {
        descripcion = collection;
    }

    /**
     * @param string
     */
    public void setPrmcode(String string) {
        prmcode = string;
    }

    /**
     * @param string
     */
    public void setRegcorr(String string) {
        regcorr = string;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("SPFListaAsociada{");
        sb.append("prmcode='").append(prmcode).append('\'');
        sb.append(", regcorr='").append(regcorr).append('\'');
        sb.append(", condcorr='").append(condcorr).append('\'');
        sb.append(", codigos=").append(codigos);
        sb.append(", descripcion=").append(descripcion);
        sb.append('}');
        return sb.toString();
    }
}
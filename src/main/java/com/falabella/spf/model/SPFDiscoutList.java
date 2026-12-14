package com.falabella.spf.model;

public class SPFDiscoutList {
    private String jarvisId;
    private String listCorr;
    private String listEstado;
    private String listTipo;
    private String listVarCod;
    private String listVarValOr;
    private String listVarValun;
    
    public String getJarvisId() {
        return this.jarvisId;
    }

    public void setJarvisId(String jarvisId) {
        this.jarvisId = jarvisId;
    }

    public String getListCorr() {
        return this.listCorr;
    }

    public void setListCorr(String listCorr) {
        this.listCorr = listCorr;
    }

    public String getListEstado() {
        return this.listEstado;
    }

    public void setListEstado(String listEstado) {
        this.listEstado = listEstado;
    }

    public String getListTipo() {
        return this.listTipo;
    }

    public void setListTipo(String listTipo) {
        this.listTipo = listTipo;
    }

    public String getListVarCod() {
        return this.listVarCod;
    }

    public void setListVarCod(String listVarCod) {
        this.listVarCod = listVarCod;
    }


    public String getListVarValOr() {
        return this.listVarValOr;
    }

    public void setListVarValOr(String listVarValOr) {
        this.listVarValOr = listVarValOr;
    }


    public String getListVarValun() {
        return this.listVarValun;
    }

    public void setListVarValun(String listVarValun) {
        this.listVarValun = listVarValun;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("SPFListaVal{");
        sb.append("listCorr='").append(listCorr).append('\'');
        sb.append(", listEstado='").append(listEstado).append('\'');
        sb.append(", listTipo='").append(listTipo).append('\'');
        sb.append(", listVarCod='").append(listVarCod).append('\'');
        sb.append(", listVarValOr='").append(listVarValOr).append('\'');
        sb.append(", listVarValun=").append(listVarValun);
        sb.append('}');
        return sb.toString();
    }
}
package com.falabella.spf.model;

public class SPFOpciones {

    private String valor = "0";
    private String texto = "SI";

    public SPFOpciones(String pValor, String pTexto) {
        valor = pValor;
        texto = pTexto;
    }

    public SPFOpciones() {
        valor = "";
        texto = "";
    }

    public String getValor() {
        return valor;
    }

    public String getTexto() {
        return texto;
    }

    public void setValor(String pValor) {
        valor = pValor;
    }

    public void setTexto(String pTexto) {
        texto = pTexto;
    }
}

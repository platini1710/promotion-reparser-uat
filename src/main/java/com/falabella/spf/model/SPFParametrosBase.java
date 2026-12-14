package com.falabella.spf.model;

public class SPFParametrosBase {

    public String NO_HAY_RETORNO = "*NOHAYRETORNO*";

    public boolean validaValorParametro(String valor) {
        return valor != null && !valor.equals(NO_HAY_RETORNO);
    }

}

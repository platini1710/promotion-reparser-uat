package com.falabella.spf.model;

import java.util.Date;

public class SPFUsuario {

    private String usucode;
    private String rolcode;
    private String usunomb;
    private String usuape;
    private String usupass;
    private String usuemail;
    private String usuaprob;
    private String acpcode;
    private String tndcode;
//    private Menu menuAsignado;
    private String atrcode;
    private String usujerval;
    private String rolcodext;
    private String usuestado;
    private String tipoUsuario;
    private Date usufechmod;
    private String usufeculog;

    public SPFUsuario() {

    }

    public String getUsuestado() {
        return usuestado;
    }

    public void setUsuestado(String usuestado) {
        this.usuestado = usuestado;
    }

    /**
     * @return Returns the rolcode.
     */
    public String getRolcode() {
        return rolcode;
    }

    /**
     * @param rolcode The rolcode to set.
     */
    public void setRolcode(String rolcode) {
        this.rolcode = rolcode;
    }

    /**
     * @return Returns the usuaprob.
     */
    public String getUsuaprob() {
        return usuaprob;
    }

    /**
     * @param usuaprob The usuaprob to set.
     */
    public void setUsuaprob(String usuaprob) {
        this.usuaprob = usuaprob;
    }

    /**
     * @return Returns the usucode.
     */
    public String getUsucode() {
        return usucode;
    }

    /**
     * @param usucode The usucode to set.
     */
    public void setUsucode(String usucode) {
        this.usucode = usucode;
    }

    /**
     * @return Returns the usuemail.
     */
    public String getUsuemail() {
        return usuemail;
    }

    /**
     * @param usuemail The usuemail to set.
     */
    public void setUsuemail(String usuemail) {
        this.usuemail = usuemail;
    }

    /**
     * @return Returns the usunomb.
     */
    public String getUsunomb() {
        return usunomb;
    }

    /**
     * @param usunomb The usunomb to set.
     */
    public void setUsunomb(String usunomb) {
        this.usunomb = usunomb;
    }

    /**
     * @return Returns the usupass.
     */
    public String getUsupass() {
        return usupass;
    }

    /**
     * @param usupass The usupass to set.
     */
    public void setUsupass(String usupass) {
        this.usupass = usupass;
    }

//    /**
//     * @return Returns the menuAsignado.
//     */
//    public Menu getMenuAsignado() {
//        return menuAsignado;
//    }
//    /**
//     * @param menuAsignado The menuAsignado to set.
//     */
//    public void setMenuAsignado(Menu menuAsignado) {
//        this.menuAsignado = menuAsignado;
//    }


    /**
     * @return Returns the acpcode.
     */
    public String getAcpcode() {
        return acpcode;
    }

    /**
     * @param acpcode The acpcode to set.
     */
    public void setAcpcode(String acpcode) {
        this.acpcode = acpcode;
    }

    public String getTndcode() {
        return tndcode;
    }

    public void setTndcode(String tndcode) {
        this.tndcode = tndcode;
    }

//    public String getUsupassDec(){
//        String decoded = "";
//        if(Parametros.esquemaCifrado.equals("cipher")){
//
//            try {
//                decoded = Cifrado.descifrar(this.usupass);
//            } catch (Exception e) {
//                // TODO Auto-generated catch block
//                e.printStackTrace();
//            }
//
//        }
//        if(Parametros.esquemaCifrado.equals("vigenere")){
//            decoded = Cifrado.vigenereDecrypt(this.usupass,"pangui");
//        }
//
//        return decoded;
//    }

    public String getAtrcode() {
        return atrcode;
    }

    public void setAtrcode(String atrcode) {
        this.atrcode = atrcode;
    }

    public String getUsujerval() {
        return usujerval;
    }

    public void setUsujerval(String usujerval) {
        this.usujerval = usujerval;
    }

    public String getRolcodext() {
        return rolcodext;
    }

    public void setRolcodext(String rolcodext) {
        this.rolcodext = rolcodext;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getUsuape() {
        return usuape;
    }

    public void setUsuape(String usuape) {
        this.usuape = usuape;
    }


    public Date getUsufechmod() {
        return usufechmod;
    }

    public void setUsufechmod(Date usufechmod) {
        this.usufechmod = usufechmod;
    }

    public String getUsufeculog() {
        return usufeculog;
    }

    public void setUsufeculog(String usufeculog) {
        this.usufeculog = usufeculog;
    }
}

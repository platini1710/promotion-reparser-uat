/*
 * Created on Jul 17, 2005
 */
package com.falabella.spf.model;

/*
 * Modificado 14/08/2006
 * Mario Maldonado Macaya
 * Nuevos campos agregados a tabla MOD_MENU
 */
public class SPFParametro {

    private String parcode;
    private String parnomb;
    private String partipo;
    private String pardistr;
    private String partipdat;
    private String parvalcode;
    private String pardefault;
    private String parvalor;
    private String parhelp;

    public SPFParametro() {
        this.parcode = "";
        this.parnomb = "";
        this.partipo = "";
        this.pardistr = "";
        this.partipdat = "";
        this.parvalcode = "";
        this.pardefault = "";
        this.parvalor = "";
        this.parhelp = "";
    }

    public SPFParametro(String parcode, String parnomb, String partipo, String pardistr, String partipdat, String parvalcode, String pardefault, String parvalor, String parhelp) {
        this.parcode = parcode;
        this.parnomb = parnomb;
        this.partipo = partipo;
        this.pardistr = pardistr;
        this.partipdat = partipdat;
        this.parvalcode = parvalcode;
        this.pardefault = pardefault;
        this.parvalor = parvalor;
        this.parhelp = parhelp;
    }

    public String getParcode() {
        return parcode;
    }

    public void setParcode(String parcode) {
        this.parcode = parcode;
    }

    public String getPardefault() {
        return pardefault;
    }

    public void setPardefault(String pardefault) {
        this.pardefault = pardefault;
    }

    public String getPardistr() {
        return pardistr;
    }

    public void setPardistr(String pardistr) {
        this.pardistr = pardistr;
    }

    public String getParnomb() {
        return parnomb;
    }

    public void setParnomb(String parnomb) {
        this.parnomb = parnomb;
    }

    public String getPartipdat() {
        return partipdat;
    }

    public void setPartipdat(String partipdat) {
        this.partipdat = partipdat;
    }

    public String getPartipo() {
        return partipo;
    }

    public void setPartipo(String partipo) {
        this.partipo = partipo;
    }

    public String getParvalcode() {
        return parvalcode;
    }

    public void setParvalcode(String parvalcode) {
        this.parvalcode = parvalcode;
    }

    public String getParvalor() {
        return parvalor;
    }

    public void setParvalor(String parvalor) {
        this.parvalor = parvalor;
    }

    public String getParhelp() {
        return parhelp;
    }

    public void setParhelp(String parhelp) {
        this.parhelp = parhelp;
    }

}

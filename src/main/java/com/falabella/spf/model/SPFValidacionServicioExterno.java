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
public class SPFValidacionServicioExterno {

    private String valcode;
    private String codsrvcodg;
    private String codsrvcode;
    private String codfldcode;
    private String codflddesc;
    private String codfldlist;
    private String ccodmaxrows;

    /**
     * @param valcode
     * @param codsrvcodg
     * @param codsrvcode
     * @param codfldcode
     * @param codflddesc
     * @param codfldlist
     * @param ccodmaxrows
     */
    public SPFValidacionServicioExterno(String valcode, String codsrvcodg, String codsrvcode, String codfldcode,
                                        String codflddesc, String codfldlist, String ccodmaxrows) {
        super();
        this.valcode = valcode;
        this.codsrvcodg = codsrvcodg;
        this.codsrvcode = codsrvcode;
        this.codfldcode = codfldcode;
        this.codflddesc = codflddesc;
        this.codfldlist = codfldlist;
        this.ccodmaxrows = ccodmaxrows;
    }

    /**
     * @return Returns the ccodmaxrows.
     */
    public String getCodmaxrows() {
        return ccodmaxrows;
    }

    /**
     * @param ccodmaxrows The ccodmaxrows to set.
     */
    public void setCodmaxrows(String ccodmaxrows) {
        this.ccodmaxrows = ccodmaxrows;
    }

    /**
     * @return Returns the codfldcode.
     */
    public String getCodfldcode() {
        return codfldcode;
    }

    /**
     * @param codfldcode The codfldcode to set.
     */
    public void setCodfldcode(String codfldcode) {
        this.codfldcode = codfldcode;
    }

    /**
     * @return Returns the codflddesc.
     */
    public String getCodflddesc() {
        return codflddesc;
    }

    /**
     * @param codflddesc The codflddesc to set.
     */
    public void setCodflddesc(String codflddesc) {
        this.codflddesc = codflddesc;
    }

    /**
     * @return Returns the codfldlist.
     */
    public String getCodfldlist() {
        return codfldlist;
    }

    /**
     * @param codfldlist The codfldlist to set.
     */
    public void setCodfldlist(String codfldlist) {
        this.codfldlist = codfldlist;
    }

    /**
     * @return Returns the codsrvcode.
     */
    public String getCodsrvcode() {
        return codsrvcode;
    }

    /**
     * @param codsrvcode The codsrvcode to set.
     */
    public void setCodsrvcode(String codsrvcode) {
        this.codsrvcode = codsrvcode;
    }

    /**
     * @return Returns the codsrvcodg.
     */
    public String getCodsrvcodg() {
        return codsrvcodg;
    }

    /**
     * @param codsrvcodg The codsrvcodg to set.
     */
    public void setCodsrvcodg(String codsrvcodg) {
        this.codsrvcodg = codsrvcodg;
    }

    /**
     * @return Returns the valcode.
     */
    public String getValcode() {
        return valcode;
    }

    /**
     * @param valcode The valcode to set.
     */
    public void setValcode(String valcode) {
        this.valcode = valcode;
    }
}
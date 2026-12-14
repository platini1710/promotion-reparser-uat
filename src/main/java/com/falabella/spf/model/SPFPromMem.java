package com.falabella.spf.model;


public class SPFPromMem {

    private String prmcode;
    private String pmemtipident;
    private String pmemtiper;
    private String pmemtipgeo;
    private String pmemtiplim;
    private String pmemvalor;
    private String pmemvalorapl;
    private String pmemmaxper;
    private String pmemmaxtot;
    private String pmemvariab;

    public SPFPromMem(String prmcode, String pmemtipident, String pmemtiper,
                      String pmemtipgeo, String pmemtiplim, String pmemvalor,
                      String pmemvalorapl, String pmemmaxper, String pmemmaxtot, String pmemvariab) {
        super();
        this.prmcode = prmcode;
        this.pmemtipident = pmemtipident;
        this.pmemtiper = pmemtiper;
        this.pmemtipgeo = pmemtipgeo;
        this.pmemtiplim = pmemtiplim;
        this.pmemvalor = pmemvalor;
        this.pmemvalorapl = pmemvalorapl;
        this.pmemmaxper = pmemmaxper;
        this.pmemmaxtot = pmemmaxtot;
        this.pmemvariab = pmemvariab;
    }

    public String getPmemvariab() {
        return pmemvariab;
    }

    public void setPmemvariab(String pmemvariab) {
        this.pmemvariab = pmemvariab;
    }

    public SPFPromMem() {
        // TODO Auto-generated constructor stub
    }

    public String getPrmcode() {
        return prmcode;
    }

    public void setPrmcode(String prmcode) {
        this.prmcode = prmcode;
    }

    public String getPmemtipident() {
        return pmemtipident;
    }

    public void setPmemtipident(String pmemtipident) {
        this.pmemtipident = pmemtipident;
    }

    public String getPmemtiper() {
        return pmemtiper;
    }

    public void setPmemtiper(String pmemtiper) {
        this.pmemtiper = pmemtiper;
    }

    public String getPmemtipgeo() {
        return pmemtipgeo;
    }

    public void setPmemtipgeo(String pmemtipgeo) {
        this.pmemtipgeo = pmemtipgeo;
    }

    public String getPmemtiplim() {
        return pmemtiplim;
    }

    public void setPmemtiplim(String pmemtiplim) {
        this.pmemtiplim = pmemtiplim;
    }

    public String getPmemvalor() {
        return pmemvalor;
    }

    public void setPmemvalor(String pmemvalor) {
        this.pmemvalor = pmemvalor;
    }

    public String getPmemvalorapl() {
        return pmemvalorapl;
    }

    public void setPmemvalorapl(String pmemvalorapl) {
        this.pmemvalorapl = pmemvalorapl;
    }

    public String getPmemmaxper() {
        return pmemmaxper;
    }

    public void setPmemmaxper(String pmemmaxper) {
        this.pmemmaxper = pmemmaxper;
    }

    public String getPmemmaxtot() {
        return pmemmaxtot;
    }

    public void setPmemmaxtot(String pmemmaxtot) {
        this.pmemmaxtot = pmemmaxtot;
    }


}
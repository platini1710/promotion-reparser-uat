package com.falabella.spf.model;


public class SPFProrateo {

  private String prmcode;
  private String prtvariab;
  private String prtoper;
  private String prtvalor;
  private String prtvaldesc;
  private String prtpdesc;
  private String prtcorr;

  public SPFProrateo(String prmcode, String prtvariab, String prtoper,
                   String prtvalor, String prtvaldesc, String prtcorr) {
    super();
    this.prmcode = prmcode;
    this.prtvariab = prtvariab;
    this.prtoper = prtoper;
    this.prtvalor = prtvalor;
    this.prtvaldesc = prtvaldesc;
    this.prtcorr=prtcorr;
  }

  public String getPrmcode() {
    return prmcode;
  }

  public void setPrmcode(String prmcode) {
    this.prmcode = prmcode;
  }


  public String getPrtvariab() {
    return prtvariab;
  }

  public void setPrtvariab(String prtvariab) {
    this.prtvariab = prtvariab;
  }


  public String getPrtoper() {
    return prtoper;
  }

  public void setPrtoper(String prtoper) {
    this.prtoper = prtoper;
  }


  public String getPrtvalor() {
    return prtvalor;
  }

  public void setPrtvalor(String prtvalor) {
    this.prtvalor = prtvalor;
  }


  public String getPrtvaldesc() {
    return prtvaldesc;
  }

  public void setPrtvaldesc(String prtvaldesc) {
    this.prtvaldesc = prtvaldesc;
  }


  public String getPrtpdesc() {
    return prtpdesc;
  }

  public void setPrtpdesc(String prtpdesc) {
    this.prtpdesc = prtpdesc;
  }


  public String getPrtcorr() {
    return prtcorr;
  }

  public void setPrtcorr(String prtcorr) {
    this.prtcorr = prtcorr;
  }

}

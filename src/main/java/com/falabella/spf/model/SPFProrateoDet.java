package com.falabella.spf.model;


public class SPFProrateoDet {

  private String prmcode;
  private String prtcodvar;
  private String prtcorr;

  public SPFProrateoDet(String prmcode, String prtcodvar, String prtcorr) {
    this.prmcode = prmcode;
    this.prtcodvar = prtcodvar;
    this.prtcorr = prtcorr;
  }

  public String getPrmcode() {
    return prmcode;
  }

  public void setPrmcode(String prmcode) {
    this.prmcode = prmcode;
  }

  public String getPrtcodvar() {
    return prtcodvar;
  }

  public void setPrtcodvar(String prtcodvar) {
    this.prtcodvar = prtcodvar;
  }

  public String getPrtcorr() {
    return prtcorr;
  }

  public void setPrtcorr(String prtcorr) {
    this.prtcorr = prtcorr;
  }

}

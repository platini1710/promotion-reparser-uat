package com.falabella.spf.model;


public class SPFModAccion {

  private String acccode;
  private String accdisplay;

  public SPFModAccion(String acccode, String accdisplay) {
    this.acccode = acccode;
    this.accdisplay = accdisplay;
  }

  public String getAcccode() {
    return acccode;
  }

  public void setAcccode(String acccode) {
    this.acccode = acccode;
  }

  public String getAccdisplay() {
    return accdisplay;
  }

  public void setAccdisplay(String accdisplay) {
    this.accdisplay = accdisplay;
  }

}

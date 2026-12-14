package com.falabella.spf.model;


public class SPFListCond {

  private String prmcode;
  private String regcorr;
  private String condcorr;
  private String pliscode;
  private String plisdesc;

  public SPFListCond(String pPrmcode, String pRegcorr, String pCondcorr, String pPliscode, String pPlisdesc){
    prmcode = pPrmcode;
    regcorr = pRegcorr;
    condcorr = pCondcorr;
    pliscode = pPliscode;
    plisdesc = pPlisdesc;
  }

  public String getPrmcode() {
    return prmcode;
  }

  public void setPrmcode(String prmcode) {
    this.prmcode = prmcode;
  }


  public String getRegcorr() {
    return regcorr;
  }

  public void setRegcorr(String regcorr) {
    this.regcorr = regcorr;
  }


  public String getCondcorr() {
    return condcorr;
  }

  public void setCondcorr(String condcorr) {
    this.condcorr = condcorr;
  }


  public String getPliscode() {
    return pliscode;
  }

  public void setPliscode(String pliscode) {
    this.pliscode = pliscode;
  }


  public String getPlisdesc() {
    return plisdesc;
  }

  public void setPlisdesc(String plisdesc) {
    this.plisdesc = plisdesc;
  }

}

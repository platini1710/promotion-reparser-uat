package com.falabella.spf.model;


public class SPFListaDet {

  private String liscorr;
  private String dliscode;
  private String dlisnomb;
  private String lisvarvalor;
  private String dlisvalor;
  private String dlisdesde;
  private String dlishasta;

  public SPFListaDet(String liscorr, String dliscode, String dlisnomb, String lisvarvalor, String dlisvalor) {
    this.liscorr = liscorr;
    this.dliscode = dliscode;
    this.dlisnomb = dlisnomb;
    this.lisvarvalor = lisvarvalor;
    this.dlisvalor = dlisvalor;
  }

  public String getLiscorr() {
    return liscorr;
  }

  public void setLiscorr(String liscorr) {
    this.liscorr = liscorr;
  }


  public String getDliscode() {
    return dliscode;
  }

  public void setDliscode(String dliscode) {
    this.dliscode = dliscode;
  }


  public String getDlisnomb() {
    return dlisnomb;
  }

  public void setDlisnomb(String dlisnomb) {
    this.dlisnomb = dlisnomb;
  }


  public String getLisvarvalor() {
    return lisvarvalor;
  }

  public void setLisvarvalor(String lisvarvalor) {
    this.lisvarvalor = lisvarvalor;
  }


  public String getDlisvalor() {
    return dlisvalor;
  }

  public void setDlisvalor(String dlisvalor) {
    this.dlisvalor = dlisvalor;
  }


  public String getDlisdesde() {
    return dlisdesde;
  }

  public void setDlisdesde(String dlisdesde) {
    this.dlisdesde = dlisdesde;
  }


  public String getDlishasta() {
    return dlishasta;
  }

  public void setDlishasta(String dlishasta) {
    this.dlishasta = dlishasta;
  }

}

package com.falabella.spf.model;


public class SPFListaVal {

  private String liscorr;
  private String lisnombre;
  private String lisvarcode;
  private String lisvarvalor;
  private String lisvarrango;
  private String listipo;
  private String lisvarvalun;
  private String lisestado;
  private String usucode;
  private String lisvarcode2;
  private String liscargdescr;
  private java.sql.Date lisfcrea;
  private String lisredondear;

  public SPFListaVal(String liscorr, String lisnombre, String lisvarcode, String lisvarvalor,
                  String lisvarrango, String listipo, String lisvarvalun, String lisestado,
                  String usucode, String lisvarcode2, String liscargdescr, String lisredondear) {
    this.liscorr = liscorr;
    this.lisnombre = lisnombre;
    this.lisvarcode = lisvarcode;
    this.lisvarvalor = lisvarvalor;
    this.listipo = listipo;
    this.lisvarvalun = lisvarvalun;
    this.lisestado = lisestado;
    this.usucode = usucode;
    this.lisvarrango = lisvarrango;
    this.lisvarcode2 = lisvarcode2;
    this.liscargdescr = liscargdescr;
    this.lisredondear = lisredondear;
  }

  public String getLiscorr() {
    return liscorr;
  }

  public void setLiscorr(String liscorr) {
    this.liscorr = liscorr;
  }

  public String getLisnombre() {
    return lisnombre;
  }

  public void setLisnombre(String lisnombre) {
    this.lisnombre = lisnombre;
  }

  public String getLisvarcode() {
    return lisvarcode;
  }

  public void setLisvarcode(String lisvarcode) {
    this.lisvarcode = lisvarcode;
  }

  public String getLisvarvalor() {
    return lisvarvalor;
  }

  public void setLisvarvalor(String lisvarvalor) {
    this.lisvarvalor = lisvarvalor;
  }

  public String getLisvarrango() {
    return lisvarrango;
  }

  public void setLisvarrango(String lisvarrango) {
    this.lisvarrango = lisvarrango;
  }

  public String getListipo() {
    return listipo;
  }

  public void setListipo(String listipo) {
    this.listipo = listipo;
  }

  public String getLisvarvalun() {
    return lisvarvalun;
  }

  public void setLisvarvalun(String lisvarvalun) {
    this.lisvarvalun = lisvarvalun;
  }

  public String getLisestado() {
    return lisestado;
  }

  public void setLisestado(String lisestado) {
    this.lisestado = lisestado;
  }

  public String getUsucode() {
    return usucode;
  }

  public void setUsucode(String usucode) {
    this.usucode = usucode;
  }

  public String getLisvarcode2() {
    return lisvarcode2;
  }

  public void setLisvarcode2(String lisvarcode2) {
    this.lisvarcode2 = lisvarcode2;
  }

  public String getLiscargdescr() {
    return liscargdescr;
  }

  public void setLiscargdescr(String liscargdescr) {
    this.liscargdescr = liscargdescr;
  }

  public java.sql.Date getLisfcrea() {
    return lisfcrea;
  }

  public void setLisfcrea(java.sql.Date lisfcrea) {
    this.lisfcrea = lisfcrea;
  }

  public String getLisredondear() {
    return lisredondear;
  }

  public void setLisredondear(String lisredondear) {
    this.lisredondear = lisredondear;
  }

}

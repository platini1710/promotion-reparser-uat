package com.falabella.spf.model;


import java.util.Date;

public class SPFTipoCupon {

  private String tcscode;
  private String tcsnombre;
  private String tcstiport;
  private String tcstipfis;
  private String tcsorig;
  private String prmcodusr;
  private Date tcsdesde;
  private Date tcshasta;
  private String tcstext;
  private String tcsmaxtrans;
  private String tcsmaxvecestr;
  private String tcsmaxveces;
  private String tcsndiasvig;
  private String tcsfuncion;
  private String tcsunidneg;
  private String tcstipcliente;
  private String tcsmonto;
  private String tcsconvenio;
  private String tcstexthtml;
  private String tcsmaxvectipcup;
  private String tcsvecestipcup;
  private String tcsvecescliente;

  public SPFTipoCupon(String tcscode, String tcstiport, String tcstipfis, String tcsorig, String prmcodusr,
                      Date tcsdesde, Date tcshasta, String tcstext,  String tcsndiasvig) {
    this.tcscode = tcscode;
    this.tcstiport = tcstiport;
    this.tcstipfis = tcstipfis;
    this.tcsorig = tcsorig;
    this.prmcodusr = prmcodusr;
    this.tcsdesde = tcsdesde;
    this.tcshasta = tcshasta;
    this.tcstext = tcstext;
    this.tcsndiasvig = tcsndiasvig;
  }

  public String getTcscode() {
    return tcscode;
  }

  public void setTcscode(String tcscode) {
    this.tcscode = tcscode;
  }


  public String getTcsnombre() {
    return tcsnombre;
  }

  public void setTcsnombre(String tcsnombre) {
    this.tcsnombre = tcsnombre;
  }


  public String getTcstiport() {
    return tcstiport;
  }

  public void setTcstiport(String tcstiport) {
    this.tcstiport = tcstiport;
  }


  public String getTcstipfis() {
    return tcstipfis;
  }

  public void setTcstipfis(String tcstipfis) {
    this.tcstipfis = tcstipfis;
  }


  public String getTcsorig() {
    return tcsorig;
  }

  public void setTcsorig(String tcsorig) {
    this.tcsorig = tcsorig;
  }


  public String getPrmcodusr() {
    return prmcodusr;
  }

  public void setPrmcodusr(String prmcodusr) {
    this.prmcodusr = prmcodusr;
  }


  public Date getTcsdesde() {
    return tcsdesde;
  }

  public void setTcsdesde(java.sql.Date tcsdesde) {
    this.tcsdesde = tcsdesde;
  }


  public Date getTcshasta() {
    return tcshasta;
  }

  public void setTcshasta(java.sql.Date tcshasta) {
    this.tcshasta = tcshasta;
  }


  public String getTcstext() {
    return tcstext;
  }

  public void setTcstext(String tcstext) {
    this.tcstext = tcstext;
  }


  public String getTcsmaxtrans() {
    return tcsmaxtrans;
  }

  public void setTcsmaxtrans(String tcsmaxtrans) {
    this.tcsmaxtrans = tcsmaxtrans;
  }


  public String getTcsmaxvecestr() {
    return tcsmaxvecestr;
  }

  public void setTcsmaxvecestr(String tcsmaxvecestr) {
    this.tcsmaxvecestr = tcsmaxvecestr;
  }


  public String getTcsmaxveces() {
    return tcsmaxveces;
  }

  public void setTcsmaxveces(String tcsmaxveces) {
    this.tcsmaxveces = tcsmaxveces;
  }


  public String getTcsndiasvig() {
    return tcsndiasvig;
  }

  public void setTcsndiasvig(String tcsndiasvig) {
    this.tcsndiasvig = tcsndiasvig;
  }


  public String getTcsfuncion() {
    return tcsfuncion;
  }

  public void setTcsfuncion(String tcsfuncion) {
    this.tcsfuncion = tcsfuncion;
  }


  public String getTcsunidneg() {
    return tcsunidneg;
  }

  public void setTcsunidneg(String tcsunidneg) {
    this.tcsunidneg = tcsunidneg;
  }


  public String getTcstipcliente() {
    return tcstipcliente;
  }

  public void setTcstipcliente(String tcstipcliente) {
    this.tcstipcliente = tcstipcliente;
  }


  public String getTcsmonto() {
    return tcsmonto;
  }

  public void setTcsmonto(String tcsmonto) {
    this.tcsmonto = tcsmonto;
  }


  public String getTcsconvenio() {
    return tcsconvenio;
  }

  public void setTcsconvenio(String tcsconvenio) {
    this.tcsconvenio = tcsconvenio;
  }


  public String getTcstexthtml() {
    return tcstexthtml;
  }

  public void setTcstexthtml(String tcstexthtml) {
    this.tcstexthtml = tcstexthtml;
  }


  public String getTcsmaxvectipcup() {
    return tcsmaxvectipcup;
  }

  public void setTcsmaxvectipcup(String tcsmaxvectipcup) {
    this.tcsmaxvectipcup = tcsmaxvectipcup;
  }


  public String getTcsvecestipcup() {
    return tcsvecestipcup;
  }

  public void setTcsvecestipcup(String tcsvecestipcup) {
    this.tcsvecestipcup = tcsvecestipcup;
  }


  public String getTcsvecescliente() {
    return tcsvecescliente;
  }

  public void setTcsvecescliente(String tcsvecescliente) {
    this.tcsvecescliente = tcsvecescliente;
  }

}

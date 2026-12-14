package com.falabella.spf.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @author Owner
 * <p>
 * To change the template for this generated type comment go to
 * Window>Preferences>Java>Code Generation>Code and Comments
 */
public class SPFPromocion {

    private String jarvisId;

    /**
     * Valor que informa Jarvis como codigo pangui (interno)
     * valor auxiliar
     */
    private String jarvisPanguiCode;

    /**
     * Valor que informa Jarvis como codigo pangui (de usuario)
     * valor auxiliar
     */
    private String jarvisPanguiUserCode;
    private String tenant;
    private String sellerAlias;
    private String prmcode;
    private String campcode;
    private String tprmcode;
    private String ctlcode;
    private String prmnomb;
    private Date prmfdesde;
    private Date prmfhasta;
    private String prmtipdesc;
    private String prmtiporig;
    private String prmredond;
    private String prmacum;
    private Integer prmprior;
    private String prmrepite;
    private String prmtipejec;
    private String prmevalobj;
    private String prmestado;
    private String prmdescrip;
    private String prmobjetivo;
    private String usucode;
    private Date prmfechacrea;
    private Date prmfechamod;
    private String prmcodusr;
    private String prmarea;
    private String uacode;
    private String prmtipdur;
    private Date prmfecgen;
    private String prmopconben;
    private String prmmotivhis;
    private String prmusumod;

    private String prmpreafec;
    private String prmsimula;
    private Date datoAux;

    private String porcCumple;
    private List<SPFRegla> reglas;
    private List<SPFHorario> horarios;
    private SPFPromLim limite;

    public SPFPromocion() {
        prmcode = "";
        campcode = "";
        tprmcode = "";
        ctlcode = "";
        prmnomb = "";
        prmfdesde = null;
        prmfhasta = null;
        prmtipdesc = "";
        prmtiporig = "";
        prmacum = "";
        prmprior = Integer.valueOf("0");
        prmrepite = "";
        prmtipejec = "";
        prmevalobj = "";
        prmestado = "";
        prmdescrip = "";
        prmobjetivo = "";
        usucode = "";
        prmfechacrea = null;
        prmfechamod = null;
        prmcodusr = "";
        prmarea = "";
        uacode = "";
        prmtipdur = "";
        prmredond = "";
        prmfecgen = null;
        prmopconben = "";
        porcCumple = null;
        prmmotivhis = "";
        prmusumod = "";
        prmpreafec = "";
        prmsimula = "";
        datoAux = null;
        reglas = new ArrayList<SPFRegla>();
        horarios = new ArrayList<SPFHorario>();
        limite = null;
        // auxiliares
        jarvisPanguiCode = null;
        jarvisPanguiUserCode = null;
    }

    public SPFPromocion(String prmcode, String campcode, String tprmcode,
                        String ctlcode, String prmnomb, Date prmfdesde, Date prmfhasta,
                        String prmtipdesc, String prmtiporig, String prmacum,
                        Integer prmprior, String prmrepite, String prmtipejec,
                        String prmevalobj, String prmestado, String prmdescrip,
                        String prmobjetivo, String usucode, Date prmfechacrea,
                        Date prmfechamod, String prmcodusr, String prmarea, String uacode) {
        super();
        this.prmcode = prmcode;
        this.campcode = campcode;
        this.tprmcode = tprmcode;
        this.ctlcode = ctlcode;
        this.prmnomb = prmnomb;
        this.prmfdesde = prmfdesde;
        this.prmfhasta = prmfhasta;
        this.prmtipdesc = prmtipdesc;
        this.prmtiporig = prmtiporig;
        this.prmacum = prmacum;
        this.prmprior = prmprior;
        this.prmrepite = prmrepite;
        this.prmtipejec = prmtipejec;
        this.prmevalobj = prmevalobj;
        this.prmestado = prmestado;
        this.prmdescrip = prmdescrip;
        this.prmobjetivo = prmobjetivo;
        this.usucode = usucode;
        this.prmfechacrea = prmfechacrea;
        this.prmfechamod = prmfechamod;
        this.prmcodusr = prmcodusr;
        this.prmarea = prmarea;
        this.uacode = uacode;
        this.porcCumple = null;
        this.reglas = new ArrayList<SPFRegla>();
        this.horarios = new ArrayList<SPFHorario>();
        this.limite = null;
    }

    public SPFPromocion(String prmcode, String campcode, String tprmcode,
                        String ctlcode, String prmnomb, Date prmfdesde, Date prmfhasta,
                        String prmtipdesc, String prmtiporig, String prmacum,
                        Integer prmprior, String prmrepite, String prmtipejec,
                        String prmevalobj, String prmestado, String prmdescrip,
                        String prmobjetivo, String usucode, Date prmfechacrea,
                        Date prmfechamod, String prmcodusr, String prmarea, String uacode,
                        String prmtipdur, String prmredond, Date prmfecgen, String prmopconben,
                        String prmmotivhis, String prmusumod, String prmpreafec, String prmsimula) {
        super();
        this.prmcode = prmcode;
        this.campcode = campcode;
        this.tprmcode = tprmcode;
        this.ctlcode = ctlcode;
        this.prmnomb = prmnomb;
        this.prmfdesde = prmfdesde;
        this.prmfhasta = prmfhasta;
        this.prmtipdesc = prmtipdesc;
        this.prmtiporig = prmtiporig;
        this.prmacum = prmacum;
        this.prmprior = prmprior;
        this.prmrepite = prmrepite;
        this.prmtipejec = prmtipejec;
        this.prmevalobj = prmevalobj;
        this.prmestado = prmestado;
        this.prmdescrip = prmdescrip;
        this.prmobjetivo = prmobjetivo;
        this.usucode = usucode;
        this.prmfechacrea = prmfechacrea;
        this.prmfechamod = prmfechamod;
        this.prmcodusr = prmcodusr;
        this.prmarea = prmarea;
        this.uacode = uacode;
        this.prmtipdur = prmtipdur;
        this.prmredond = prmredond;
        this.prmfecgen = prmfecgen;
        this.prmopconben = prmopconben;
        this.porcCumple = null;
        this.prmmotivhis = prmmotivhis;
        this.prmusumod = prmusumod;
        this.prmpreafec = prmpreafec;
        this.prmsimula = prmsimula;
        this.reglas = new ArrayList<SPFRegla>();
        this.horarios = new ArrayList<SPFHorario>();
        this.limite = null;
    }

    public SPFPromocion(String prmcode, String campcode, String tprmcode,
                        String ctlcode, String prmnomb, Date prmfdesde, Date prmfhasta,
                        String prmtipdesc, String prmtiporig, String prmacum,
                        Integer prmprior, String prmrepite, String prmtipejec,
                        String prmevalobj, String prmestado, String prmdescrip,
                        String prmobjetivo, String usucode, Date prmfechacrea,
                        Date prmfechamod, String prmcodusr, String prmarea, String uacode,
                        String prmtipdur, String prmredond, Date prmfecgen, String prmopconben,
                        String prmmotivhis, String prmusumod, String prmpreafec, String prmsimula, Date datoAux) {
        super();
        this.prmcode = prmcode;
        this.campcode = campcode;
        this.tprmcode = tprmcode;
        this.ctlcode = ctlcode;
        this.prmnomb = prmnomb;
        this.prmfdesde = prmfdesde;
        this.prmfhasta = prmfhasta;
        this.prmtipdesc = prmtipdesc;
        this.prmtiporig = prmtiporig;
        this.prmacum = prmacum;
        this.prmprior = prmprior;
        this.prmrepite = prmrepite;
        this.prmtipejec = prmtipejec;
        this.prmevalobj = prmevalobj;
        this.prmestado = prmestado;
        this.prmdescrip = prmdescrip;
        this.prmobjetivo = prmobjetivo;
        this.usucode = usucode;
        this.prmfechacrea = prmfechacrea;
        this.prmfechamod = prmfechamod;
        this.prmcodusr = prmcodusr;
        this.prmarea = prmarea;
        this.uacode = uacode;
        this.prmtipdur = prmtipdur;
        this.prmredond = prmredond;
        this.prmfecgen = prmfecgen;
        this.prmopconben = prmopconben;
        this.porcCumple = null;
        this.prmmotivhis = prmmotivhis;
        this.prmusumod = prmusumod;
        this.prmpreafec = prmpreafec;
        this.prmsimula = prmsimula;
        this.datoAux = datoAux;
        this.reglas = new ArrayList<SPFRegla>();
        this.horarios = new ArrayList<SPFHorario>();
        this.limite = null;
    }

    public String getJarvisId() {
        return jarvisId;
    }

    public void setJarvisId(String jarvisId) {
        this.jarvisId = jarvisId;
    }

    public String getTenant() {
        return tenant;
    }

    public void setTenant(String tenant) {
        this.tenant = tenant;
    }

    public void setSellerAlias(String sellerAlias) {
        this.sellerAlias = sellerAlias;
    }

    public String getSellerAlias() {
        return sellerAlias;
    }

    public Date getDatoAux() {
        return datoAux;
    }

    public void setDatoAux(Date datoAux) {
        this.datoAux = datoAux;
    }

    public String getPrmcode() {
        return prmcode;
    }

    public String getCampcode() {
        return campcode;
    }

    public String getTprmcode() {
        return tprmcode;
    }

    public String getCtlcode() {
        return ctlcode;
    }

    public String getPrmnomb() {
        return prmnomb;
    }

    public Date getPrmfdesde() {
        return prmfdesde;
    }

    public Date getPrmfhasta() {
        return prmfhasta;
    }

    public String getPrmtiporig() {
        return prmtiporig;
    }

    public String getPrmacum() {
        return prmacum;
    }

    public Integer getPrmprior() {
        return prmprior;
    }

    public String getPrmrepite() {
        return prmrepite;
    }

    public String getPrmtipejec() {
        return prmtipejec;
    }

    public String getPrmevalobj() {
        return prmevalobj;
    }

    public String getPrmestado() {
        return prmestado;
    }

    public String getPrmdescrip() {
        return prmdescrip;
    }

    public String getPrmobjetivo() {
        return prmobjetivo;
    }

    public void setPrmcode(String pPrmcode) {
        prmcode = pPrmcode;
    }

    public void setCampcode(String pCampcode) {
        campcode = pCampcode;
    }

    public void setTprmcode(String pTprmcode) {
        tprmcode = pTprmcode;
    }

    public void setCtlcode(String pCtlcode) {
        ctlcode = pCtlcode;
    }

    public void setPrmnomb(String pPrmnomb) {
        prmnomb = pPrmnomb;
    }

    public void setPrmfdesde(Date pPrmfdesde) {
        prmfdesde = pPrmfdesde;
    }

    public void setPrmfhasta(Date pPrmfhasta) {
        prmfhasta = pPrmfhasta;
    }

    public void setPrmtiporig(String pPrmtiporig) {
        prmtiporig = pPrmtiporig;
    }

    public void setPrmacum(String pPrmacum) {
        prmacum = pPrmacum;
    }

    public void setPrmprior(Integer pPrmprior) {
        prmprior = pPrmprior;
    }

    public void setPrmrepite(String pPrmrepite) {
        prmrepite = pPrmrepite;
    }

    public void setPrmtipejec(String pPrmtipejec) {
        prmtipejec = pPrmtipejec;
    }

    public void setPrmevalobj(String pPrmevalobj) {
        prmevalobj = pPrmevalobj;
    }

    public void setPrmestado(String pPrmestado) {
        prmestado = pPrmestado;
    }

    public void setPrmdescrip(String pPrmdescrip) {
        prmdescrip = pPrmdescrip;
    }

    public void setPrmobjetivo(String pPrmobjetivo) {
        prmobjetivo = pPrmobjetivo;
    }

    /**
     * @return
     */
    public String getPrmtipdesc() {
        return prmtipdesc;
    }

    /**
     * @param string
     */
    public void setPrmtipdesc(String string) {
        prmtipdesc = string;
    }

    /**
     * @return Returns the prmcodusr.
     */
    public String getPrmcodusr() {
        return prmcodusr;
    }

    /**
     * @param prmcodusr The prmcodusr to set.
     */
    public void setPrmcodusr(String prmcodusr) {
        this.prmcodusr = prmcodusr;
    }

    /**
     * @return Returns the prmfechacrea.
     */
    public Date getPrmfechacrea() {
        return prmfechacrea;
    }

    /**
     * @param prmfechacrea The prmfechacrea to set.
     */
    public void setPrmfechacrea(Date prmfechacrea) {
        this.prmfechacrea = prmfechacrea;
    }
    /**
     * @return Returns the prmfechamod.
     */

    /**
     * @return Returns the usucode.
     */
    public String getUsucode() {
        return usucode;
    }

    /**
     * @param usucode The usucode to set.
     */
    public void setUsucode(String usucode) {
        this.usucode = usucode;
    }

    /**
     * @return Returns the prmarea.
     */
    public String getPrmarea() {
        return prmarea;
    }

    /**
     * @param prmarea The prmarea to set.
     */
    public void setPrmarea(String prmarea) {
        this.prmarea = prmarea;
    }


    /**
     * @return Returns the uacode.
     */
    public String getUacode() {
        return uacode;
    }

    /**
     * @param uacode The uacode to set.
     */
    public void setUacode(String uacode) {
        this.uacode = uacode;
    }


    public String getPrmtipdur() {
        return prmtipdur;
    }


    public void setPrmtipdur(String prmtipdur) {
        this.prmtipdur = prmtipdur;
    }


    public String getPrmredond() {
        return prmredond;
    }


    public void setPrmredond(String prmredond) {
        this.prmredond = prmredond;
    }


    public Date getPrmfecgen() {
        return prmfecgen;
    }


    public void setPrmfecgen(Date prmfecgen) {
        this.prmfecgen = prmfecgen;
    }


    public String getPrmopconben() {
        return prmopconben;
    }


    public void setPrmopconben(String prmopconben) {
        this.prmopconben = prmopconben;
    }


    public String getPorcCumple() {
        return porcCumple;
    }


    public void setPorcCumple(String porcCumple) {
        this.porcCumple = porcCumple;
    }


    public Date getPrmfechamod() {
        return prmfechamod;
    }


    public void setPrmfechamod(Date prmfechamod) {
        this.prmfechamod = prmfechamod;
    }


    public String getPrmmotivhis() {
        return prmmotivhis;
    }


    public void setPrmmotivhis(String prmmotivhis) {
        this.prmmotivhis = prmmotivhis;
    }


    public String getPrmusumod() {
        return prmusumod;
    }


    public void setPrmusumod(String prmusumod) {
        this.prmusumod = prmusumod;
    }


    public String getPrmpreafec() {
        return prmpreafec;
    }


    public void setPrmpreafec(String prmpreafec) {
        this.prmpreafec = prmpreafec;
    }


    public String getPrmsimula() {
        return prmsimula;
    }


    public void setPrmsimula(String prmsimula) {
        this.prmsimula = prmsimula;
    }

    public void setReglas(List<SPFRegla> reglas) {
        this.reglas = reglas;
    }

    public List<SPFRegla> getReglas() {
        return reglas;
    }

    public List<SPFHorario> getHorarios() {
        return horarios;
    }

    public void setHorarios(List<SPFHorario> horarios) {
        this.horarios = horarios;
    }

    public SPFPromLim getLimite() {
        return limite;
    }

    public void setLimite(SPFPromLim limite) {
        this.limite = limite;
    }

    // -------------------------------------------------------------------

    public String getJarvisPanguiCode() {
        return jarvisPanguiCode;
    }

    public void setJarvisPanguiCode(String jarvisPanguiCode) {
        this.jarvisPanguiCode = jarvisPanguiCode;
    }

    public String getJarvisPanguiUserCode() {
        return jarvisPanguiUserCode;
    }

    public void setJarvisPanguiUserCode(String jarvisPanguiUserCode) {
        this.jarvisPanguiUserCode = jarvisPanguiUserCode;
    }


    // -------------------------------------------------------------------

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("SPFPromocion{");
        sb.append("prmcode='").append(prmcode).append('\'');
        sb.append(", campcode='").append(campcode).append('\'');
        sb.append(", tprmcode='").append(tprmcode).append('\'');
        sb.append(", ctlcode='").append(ctlcode).append('\'');
        sb.append(", prmnomb='").append(prmnomb).append('\'');
        sb.append(", prmfdesde=").append(prmfdesde);
        sb.append(", prmfhasta=").append(prmfhasta);
        sb.append(", prmtipdesc='").append(prmtipdesc).append('\'');
        sb.append(", prmtiporig='").append(prmtiporig).append('\'');
        sb.append(", prmredond='").append(prmredond).append('\'');
        sb.append(", prmacum='").append(prmacum).append('\'');
        sb.append(", prmprior=").append(prmprior);
        sb.append(", prmrepite='").append(prmrepite).append('\'');
        sb.append(", prmtipejec='").append(prmtipejec).append('\'');
        sb.append(", prmevalobj='").append(prmevalobj).append('\'');
        sb.append(", prmestado='").append(prmestado).append('\'');
        sb.append(", prmdescrip='").append(prmdescrip).append('\'');
        sb.append(", prmobjetivo='").append(prmobjetivo).append('\'');
        sb.append(", usucode='").append(usucode).append('\'');
        sb.append(", prmfechacrea=").append(prmfechacrea);
        sb.append(", prmfechamod=").append(prmfechamod);
        sb.append(", prmcodusr='").append(prmcodusr).append('\'');
        sb.append(", prmarea='").append(prmarea).append('\'');
        sb.append(", uacode='").append(uacode).append('\'');
        sb.append(", prmtipdur='").append(prmtipdur).append('\'');
        sb.append(", prmfecgen=").append(prmfecgen);
        sb.append(", prmopconben='").append(prmopconben).append('\'');
        sb.append(", prmmotivhis='").append(prmmotivhis).append('\'');
        sb.append(", prmusumod='").append(prmusumod).append('\'');
        sb.append(", prmpreafec='").append(prmpreafec).append('\'');
        sb.append(", prmsimula='").append(prmsimula).append('\'');
        sb.append(", datoAux=").append(datoAux);
        sb.append(", porcCumple='").append(porcCumple).append('\'');
        sb.append(", reglas=").append(reglas);
        sb.append(", horarios=").append(horarios);
        sb.append(", limite=").append(limite);
        sb.append('}');
        return sb.toString();
    }
}
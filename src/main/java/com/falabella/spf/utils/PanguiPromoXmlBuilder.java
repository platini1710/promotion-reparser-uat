package com.falabella.spf.utils;

import com.falabella.spf.dao.*;
import com.falabella.spf.logger.LoggerService;
import com.falabella.spf.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
import java.util.*;

/**
 * Genera archivos XML de promociones. Similar a lo que hace el BPA Pangui.
 * Generación de archivos full y parcial.
 */
@Component
public class PanguiPromoXmlBuilder {

    private final static LoggerService loggerService = new LoggerService();
    private final ListaValDAO listaValDAO;

    private PromocionDAO promotionDAO;
    private ReglaDAO reglaDAO;
    private SPFCondicionAccionDAO spfCondicionAccionDAO;
    private ListaAsociadaDAO listaAsociadaDAO;
    private HorarioDAO horarioDAO;
    private ProrrateoDAO prorrateoDAO;
    private ProrrateoDetDAO prorrateoDetDAO;
    private ListaValDAO spfListaValDAO;
    private ListaDetDAO listaDetDAO;
    private ParametroDAO parametroDAO;
    private AtributoDAO atributoDAO;
    private TipoCuponDAO tipoCuponDAO;
    private ModAccionDAO modAccionDAO;
    private EnvioPromDAO envioPromDAO;

    @Value("${import.promotion.user-code}")
    private String userCode;

    public PanguiPromoXmlBuilder(ListaValDAO listaValDAO) {
        this.listaValDAO = listaValDAO;
    }

    /**
     * Genera el XML completo como String.
     *
     * @return String con el XML en encoding ISO-8859-1
     */
    public String buildFull(String seller) throws Exception {

        List<SPFPromocion> promocionList = promotionDAO.getListToSendStores("1", seller);
        if (CollectionUtils.isEmpty(promocionList)) {
            loggerService.logWarning("pangui promotions not found");
            return null;
        }

        Document doc = createDocument();
        Element root = doc.createElement("pangui");
        doc.appendChild(root);

        // comenzar a construir el XML a partir de las promociones en lista.
        String rDate = UtilsString.getStrDateFormat_dd_MM_yyyy_HH_mm_ss(new Date());
        String secuencia = envioPromDAO.getUniqueIdEnvioProm(seller);
        SPFRecarga spfRecarga = new SPFRecarga("", rDate, "", "127.0.0.1", "activar",
                "full", secuencia, userCode);
        appendRecarga(doc, root, spfRecarga);

        // Atributos
        List<SPFAtributo> atributoList = atributoDAO.findByAll2(seller);
        if (!CollectionUtils.isEmpty(atributoList))
            appendSimpleSection(doc, root,"PRM_ATRIBUTO", atributoList, this::recargaAtributo);
        else
            appendEmpty(doc, root, "PRM_ATRIBUTO");


//        appendSimpleSection(doc, root, "PRM_ARTBEN",      promo.getArtBenes(),         this::recargaArtBen);  // no va
//        appendSimpleSection(doc, root, "PRM_TAG",         promo.getTags(),             this::recargaTag); // no va
//        appendEmpty(doc, root, "PRM_TEXTOS");     // no va

        // promociones
        appendSimpleSection(doc, root,"PRM_PROMOCION", promocionList, this::recargaPromocion);

        // reglas
        List<SPFRegla> reglaList = reglaDAO.findByEstadoAndAcpcode("V", "1",seller);
        if (CollectionUtils.isEmpty(reglaList)) {
            loggerService.logWarning("pangui rules not found");
            return null;
        }
        appendSimpleSection(doc, root, "PRM_REGLA", reglaList, this::recargaRegla);

        // Condiciones
        List<SPFCondicionAccion> condicionAccionList = spfCondicionAccionDAO.findByEstadoAndAcpcode("V", "1",seller);
        if (CollectionUtils.isEmpty(condicionAccionList)) {
            loggerService.logWarning("pangui conditions not found");
            return null;
        }
        appendSimpleSection(doc, root, "PRM_CONDICION",   condicionAccionList,      this::recargaCondicion);

        // Lista Condiciones
        List<SPFListCond> listCondList = listaAsociadaDAO.findByEstadoAndAcpcode("V", "1", seller);
        if (!CollectionUtils.isEmpty(listCondList))
            appendSimpleSection(doc, root, "PRM_LISTCOND",    listCondList,  this::recargaListCond);
        else
            appendEmpty(doc, root, "PRM_LISTCOND");

//        appendEmpty(doc, root, "PRM_SKUPLU"); // no va

        // Horarios
        List<String> prmcodeList = promocionList.stream()
                .map(SPFPromocion::getPrmcode)
                .filter(StringUtils::hasLength)
                .toList();
        if (!CollectionUtils.isEmpty(prmcodeList)) {
            List<SPFHorario> horarioList = horarioDAO.findByPrmcodeList(prmcodeList,seller);
            if(!CollectionUtils.isEmpty(horarioList))
                appendSimpleSection(doc, root, "PRM_HORARIO", horarioList, this::recargaHorario);
            else
                appendEmpty(doc, root, "PRM_HORARIO");
        } else
            appendEmpty(doc, root, "PRM_HORARIO");

//        appendEmpty(doc, root, "PRM_STOCK");          // no va
//        appendEmpty(doc, root, "PRM_DATOSPRODUCTO");  // no va

        // Prorrateo
        List<SPFProrateo> prorateoList = prorrateoDAO.findyEstadoAndAcpcode("V", "1", seller);
        if (!CollectionUtils.isEmpty(prorateoList))
            appendSimpleSection(doc, root, "PRM_PRORRATEO", prorateoList, this::recargaProrrateo);
        else
            appendEmpty(doc, root, "PRM_PRORRATEO");

        // Detalle Prorrateo
        if (!CollectionUtils.isEmpty(prorateoList)) {
            List<SPFProrateoDet> prorateoDetList = new ArrayList<>();
            for (SPFProrateo spfProrateo : prorateoList) {
                try {
                    List<SPFProrateoDet> result = prorrateoDetDAO.findByPrmcodeAndPrtcorr(spfProrateo.getPrmcode(), spfProrateo.getPrtcorr(), seller);
                    if (!CollectionUtils.isEmpty(result))
                        prorateoDetList.addAll(result);
                } catch (Exception ex) {

                }
            }
            if (!CollectionUtils.isEmpty(prorateoDetList))
                appendSimpleSection(doc, root, "PRM_PRORATEO_DET", prorateoDetList, this::recargaProrateoDet);
            else
                appendEmpty(doc, root, "PRM_PRORATEO_DET");
        } else
            appendEmpty(doc, root, "PRM_PRORATEO_DET");


//        appendEmpty(doc, root, "PRM_ESTADO_LOCAL");   // no va
//        appendEmpty(doc, root, "PRM_PROMLIM");        // no va
//        appendEmpty(doc, root, "PRM_PROM_MEM");       // no va

        // Parametros
        Collection parametroCollection = parametroDAO.findByTipo("M", seller);
        if (!CollectionUtils.isEmpty(parametroCollection)) {
            List<SPFParametro> parametroList = new ArrayList<>(parametroCollection);
            appendSimpleSection(doc, root, "PRM_PARAMETRO", parametroList, this::recargaParametro);
        } else
            appendEmpty(doc, root, "PRM_PARAMETRO");

        // Acciones
        List<SPFModAccion> modAccionList = modAccionDAO.findList(seller);
        if (!CollectionUtils.isEmpty(modAccionList))
            appendSimpleSection(doc, root, "MOD_ACCION", modAccionList, this::recargaAccion);
        else
            appendEmpty(doc, root, "MOD_ACCION");

//        appendEmpty(doc, root, "PRM_MATRIZ");         // no va
//        appendEmpty(doc, root, "PRM_DET_MATRIZ");     // no va

        // Listas
        List<SPFListaVal> listaValList = listaValDAO.findAllVigenteAndAcpcode("1", seller);
        if (!CollectionUtils.isEmpty(listaValList))
            appendSimpleSection(doc, root, "PRM_LISTA_VAL", listaValList, this::recargaListaVal);
        else
            appendEmpty(doc, root, "PRM_LISTA_VAL");

        // Detalle de listas
        List<SPFListaDet> listaDetList = listaDetDAO.findAllVigenteAndAcpcode("1", seller);
        if (!CollectionUtils.isEmpty(listaDetList))
            appendSimpleSection(doc, root, "PRM_LISTA_DET", listaDetList, this::recargaListaDet);
        else
            appendEmpty(doc, root, "PRM_LISTA_DET");


//        appendSimpleSection(doc, root, "PRM_LISTA_DET_RANGO", promo.getListaDetRangos(), this::recargaListaDetRango); // no por ahora
//        appendEmpty(doc, root, "PRM_LISTA_DET_NX");   // no por ahora
//        appendEmpty(doc, root, "PRM_LISTA_DET_COMBO");    // no por ahora
//        appendEmpty(doc, root, "PRM_LISTA_DET_COMBO2");   // no por ahora
//        appendEmpty(doc, root, "PRM_LISTA_DET_2COD");     // no por ahora
//        appendEmpty(doc, root, "PRM_LISTA_VALE_VAL");     // no va

//        appendEmpty(doc, root, "SOR_SORTEO");         // no va
//        appendEmpty(doc, root, "SOR_SORTEO_DET");     // no va

//        appendEmpty(doc, root, "SOR_PREMIO");         //no va

//        appendEmpty(doc, root, "FUT_TRJ_EXCLUIR");    // no va por ahora

        // Tipo cupon
        List<SPFTipoCupon> tipoCuponList = tipoCuponDAO.findActivesByDate(new Date(), seller);
        if (!CollectionUtils.isEmpty(tipoCuponList))
            appendSimpleSection(doc, root, "FUT_TIPO_CUPON", tipoCuponList, this::recargaTipoCupon);
        else
            appendEmpty(doc, root, "FUT_TIPO_CUPON");

//        appendSimpleSection(doc, root, "VAL_RANGO_SRX",   promo.getValRangoSrxs(),    this::recargaValRangoSrx);  // no va

//        appendEmpty(doc, root, "CPRRJREF");       // no va
//        appendEmpty(doc, root, "CPRRJEEF");       // no va

//        appendEmpty(doc, root, "PRM_ATRIBVALOR");     // no va
//        appendEmpty(doc, root, "PRM_ATRIBVALOR_DET"); // no va
//        appendEmpty(doc, root, "PRM_PRORATEO_CTA");   // no va

        return toXmlString(doc);
    }

    public String buildParcial(Long prmcode, String operationType, String seller) throws Exception {
        loggerService.logInfo("buildParcial: START - prmcode=" + prmcode + ", operationType=" + operationType + ", seller=" + seller);
        if (prmcode == null || prmcode <= 0)
            return null;

        loggerService.logInfo("Calling promotionDAO.findByPrmcode(" + prmcode + ", " + seller + ")");
        SPFPromocion promocion = promotionDAO.findByPrmcode(prmcode, seller);
        loggerService.logInfo("promotionDAO.findByPrmcode returned: " + (promocion != null ? "FOUND" : "NULL"));
        if (promocion == null) {
            loggerService.logWarning("pangui promotion not found: "+prmcode);
            return null;
        }

        Document doc = createDocument();
        Element root = doc.createElement("pangui");
        doc.appendChild(root);

        // comenzar a construir el XML a partir de las promociones en lista.
        loggerService.logInfo("Calling envioPromDAO.getUniqueIdEnvioProm(" + seller + ")");
        String rDate = UtilsString.getStrDateFormat_dd_MM_yyyy_HH_mm_ss(new Date());
        String secuencia = envioPromDAO.getUniqueIdEnvioProm(seller);
        SPFRecarga spfRecarga = new SPFRecarga("", rDate, "", "127.0.0.1", operationType,
                "parcial", secuencia, userCode);
        appendRecarga(doc, root, spfRecarga);
        loggerService.logInfo(" envioPromDAO.getUniqueIdEnvioProm returned: " + secuencia);

        // promociones
        List<SPFPromocion> promocionList = Arrays.asList(promocion);
        appendSimpleSection(doc, root,"PRM_PROMOCION", promocionList, this::recargaPromocion);

        // reglas
        loggerService.logInfo("Calling reglaDAO.findByPrmcode(" + prmcode + ")");
        List<SPFRegla> reglaList = reglaDAO.findByPrmcode(prmcode, seller);
        loggerService.logInfo("reglaDAO.findByPrmcode returned: " + (CollectionUtils.isEmpty(reglaList) ? "EMPTY" : reglaList.size() + " items"));
        if (CollectionUtils.isEmpty(reglaList)) {
            loggerService.logWarning("pangui rules not found");
            return null;
        }
        appendSimpleSection(doc, root, "PRM_REGLA", reglaList, this::recargaRegla);

        // Condiciones
        loggerService.logInfo("Calling spfCondicionAccionDAO.findByPrmcode(" + prmcode + ")");
        List<SPFCondicionAccion> condicionAccionList = spfCondicionAccionDAO.findByPrmcode(prmcode, seller);
        loggerService.logInfo("spfCondicionAccionDAO.findByPrmcode returned: " + (CollectionUtils.isEmpty(condicionAccionList) ? "EMPTY" : condicionAccionList.size() + " items"));
        if (CollectionUtils.isEmpty(condicionAccionList)) {
            loggerService.logWarning("pangui conditions not found");
            return null;
        }
        appendSimpleSection(doc, root, "PRM_CONDICION",   condicionAccionList,      this::recargaCondicion);

        // Lista Condiciones
        loggerService.logInfo("Calling listaAsociadaDAO.findByPrmcode(" + prmcode + ", " + seller + ")");
        List<SPFListCond> listCondList = listaAsociadaDAO.findByPrmcode(prmcode, seller);
        loggerService.logInfo("listaAsociadaDAO.findByPrmcode returned: " + (CollectionUtils.isEmpty(listCondList) ? "EMPTY" : listCondList.size() + " items"));
        if (!CollectionUtils.isEmpty(listCondList))
            appendSimpleSection(doc, root, "PRM_LISTCOND",    listCondList,  this::recargaListCond);
        else
            appendEmpty(doc, root, "PRM_LISTCOND");

        // Horarios
        loggerService.logInfo("Calling horarioDAO.findByPrmcode(" + prmcode + ", " + seller + ")");
        List<SPFHorario> horarioList = horarioDAO.findByPrmcode(prmcode, seller);
        loggerService.logInfo("horarioDAO.findByPrmcode returned: " + (CollectionUtils.isEmpty(horarioList) ? "EMPTY" : horarioList.size() + " items"));
        if(!CollectionUtils.isEmpty(horarioList))
            appendSimpleSection(doc, root, "PRM_HORARIO", horarioList, this::recargaHorario);
        else
            appendEmpty(doc, root, "PRM_HORARIO");

        // Prorrateo
        loggerService.logInfo("Calling prorrateoDAO.findByPrmcode(" + prmcode + ", " + seller + ")");
        List<SPFProrateo> prorateoList = prorrateoDAO.findByPrmcode(prmcode, seller);
        loggerService.logInfo("prorrateoDAO.findByPrmcode returned: " + (CollectionUtils.isEmpty(prorateoList) ? "EMPTY" : prorateoList.size() + " items"));
        if (!CollectionUtils.isEmpty(prorateoList))
            appendSimpleSection(doc, root, "PRM_PRORRATEO", prorateoList, this::recargaProrrateo);
        else
            appendEmpty(doc, root, "PRM_PRORRATEO");

        // Detalle Prorrateo
        if (!CollectionUtils.isEmpty(prorateoList)) {
            loggerService.logInfo("Calling prorrateoDetDAO.findByPrmcode(" + prmcode + ", " + seller + ")");
            List<SPFProrateoDet> prorateoDetList = prorrateoDetDAO.findByPrmcode(prmcode, seller);
            loggerService.logInfo("prorrateoDetDAO.findByPrmcode returned: " + (CollectionUtils.isEmpty(prorateoDetList) ? "EMPTY" : prorateoDetList.size() + " items"));
            if (!CollectionUtils.isEmpty(prorateoDetList))
                appendSimpleSection(doc, root, "PRM_PRORATEO_DET", prorateoDetList, this::recargaProrateoDet);
            else
                appendEmpty(doc, root, "PRM_PRORATEO_DET");
        } else
            appendEmpty(doc, root, "PRM_PRORATEO_DET");

        // Listas
        String codigoLista = "";
        for (SPFRegla spfRegla : reglaList) {
            if ("ListaDescuentos".equals(spfRegla.getAcccode().trim())) {
                for (SPFCondicionAccion clausula : condicionAccionList) {
                    if (clausula.getRegcorr().equals(spfRegla.getRegcorr())) {
                        codigoLista = clausula.getCondvalor().trim();
                        break;
                    }
                }
                break;
            }
        }
            if (StringUtils.hasLength(codigoLista) && codigoLista.matches("-?\\d+(\\.\\d+)?")) {
                loggerService.logInfo("Calling listaValDAO.findByLiscorr(" + codigoLista + ", " + seller + ")");
                List<SPFListaVal> listaValList = listaValDAO.findByLiscorr(Long.parseLong(codigoLista), seller);
                loggerService.logInfo("listaValDAO.findByLiscorr returned: " + (CollectionUtils.isEmpty(listaValList) ? "EMPTY" : listaValList.size() + " items"));
            if (!CollectionUtils.isEmpty(listaValList))
                appendSimpleSection(doc, root, "PRM_LISTA_VAL", listaValList, this::recargaListaVal);
            else
                appendEmpty(doc, root, "PRM_LISTA_VAL");
        }

            // Detalle de listas
            if (StringUtils.hasLength(codigoLista) && codigoLista.matches("-?\\d+(\\.\\d+)?")) {
                loggerService.logInfo("Calling listaDetDAO.findByLiscorr(" + codigoLista + ", " + seller + ")");
                List<SPFListaDet> listaDetList = listaDetDAO.findByLiscorr(Long.parseLong(codigoLista), seller);
                loggerService.logInfo("listaDetDAO.findByLiscorr returned: " + (CollectionUtils.isEmpty(listaDetList) ? "EMPTY" : listaDetList.size() + " items"));
            if (!CollectionUtils.isEmpty(listaDetList))
                appendSimpleSection(doc, root, "PRM_LISTA_DET", listaDetList, this::recargaListaDet);
            else
                appendEmpty(doc, root, "PRM_LISTA_DET");
        }

        // Tipo cupon
        String tipoCupon = "";
        for (SPFRegla spfRegla : reglaList) {
            if ("EntregaCuponSeriado".equals(spfRegla.getAcccode().trim())) {
                for (SPFCondicionAccion clausula : condicionAccionList) {
                    if (clausula.getRegcorr().equals(spfRegla.getRegcorr())) {
                        tipoCupon = clausula.getCondvalor().trim();
                        break;
                    }
                }
                break;
            }
        }
            if (StringUtils.hasLength(tipoCupon) && tipoCupon.matches("-?\\d+(\\.\\d+)?")) {
                loggerService.logInfo("Calling tipoCuponDAO.findByTcscode(" + tipoCupon + ", " + seller + ")");
                SPFTipoCupon spfTipoCupon = tipoCuponDAO.findByTcscode(Long.parseLong(tipoCupon), seller);
                loggerService.logInfo("tipoCuponDAO.findByTcscode returned: " + (spfTipoCupon != null ? "FOUND" : "NULL"));
            if (spfTipoCupon != null)
                appendSimpleSection(doc, root, "FUT_TIPO_CUPON", Arrays.asList(spfTipoCupon), this::recargaTipoCupon);
            else
                appendEmpty(doc, root, "FUT_TIPO_CUPON");

            return toXmlString(doc);
        }

        return toXmlString(doc);
    }

    // ── Secciones ────────────────────────────────────────────────────────────

    private void appendRecarga(Document doc, Element root, SPFRecarga r) {
        if (r == null) return;
        Element el = doc.createElement("PRM_RECARGA");
        attr(el, "empresa",    r.getEmpresa());
        attr(el, "fecha",      r.getFecha());
        attr(el, "instancia",  r.getInstancia());
        attr(el, "ip",         r.getIp());
        attr(el, "operacion",  r.getOperacion());
        attr(el, "promociones",r.getPromociones());
        attr(el, "secuencia",  r.getSecuencia());
        attr(el, "usuario",    r.getUsuario());
        root.appendChild(el);
    }

    // ── Mapeadores de cada inner class a elemento <r> ────────────────────────

    private Element recargaAtributo(Document doc, SPFAtributo a) {
        Element r = doc.createElement("r");
        attr(r, "ATRCODE",       a.getAtrcode());
        attr(r, "ATRDEFAULT",    a.getAtrdefault());
        attr(r, "ATRDISPLAY",    a.getAtrdisplay());
        attr(r, "ATRHAYDEFAULT", a.getAtrhaydefault());
        attr(r, "ATRTIPDAT",     a.getAtrtipdat());
        attr(r, "ATRTIPO",       a.getAtrtipo());
        attr(r, "ENTNOMB",       a.getEntnomb());
        return r;
    }

    private Element recargaArtBen(Document doc, SPFArtben a) {
        Element r = doc.createElement("r");
        attr(r, "CUPCODE",   a.getCupcode());
        attr(r, "CUPTEXTO",  a.getCuptexto());
        return r;
    }

    private Element recargaTag(Document doc, SPFModTag t) {
        Element r = doc.createElement("r");
        attr(r, "TAGCODE",   t.getTagcode());
        attr(r, "TAGVALDEF", t.getTagvaldef());
        return r;
    }

    private Element recargaPromocion(Document doc, SPFPromocion p) {
        Element r = doc.createElement("r");
        attr(r, "CAMPCODE",    p.getCampcode());
        attr(r, "CTLCODE",     p.getCtlcode());
        attr(r, "PRMACUM",     p.getPrmacum());
        attr(r, "PRMAREA",     p.getPrmarea());
        attr(r, "PRMCODE",     p.getPrmcode());
        attr(r, "PRMCODUSR",   p.getPrmcodusr());
        attr(r, "PRMESTADO",   p.getPrmestado());

        String fdesde = "";
        if (p.getPrmfdesde() != null)
            fdesde = UtilsString.getStrDateFormat_ddMMyyyy(p.getPrmfdesde());
        attr(r, "PRMFDESDE",   fdesde);

        String fgen = "";
        if (p.getPrmfecgen() != null)
            fgen = UtilsString.getStrDateFormat_ddMMyyyy(p.getPrmfecgen());
        attr(r, "PRMFECGEN",   fgen);

        String fhasta = "";
        if (p.getPrmfhasta() != null)
            fhasta = UtilsString.getStrDateFormat_ddMMyyyy(p.getPrmfhasta());
        attr(r, "PRMFHASTA",   fhasta);

        attr(r, "PRMNOMB",     p.getPrmnomb());
        attr(r, "PRMOPCONBEN", p.getPrmopconben());
        attr(r, "PRMPREAFEC",  p.getPrmpreafec());
        attr(r, "PRMPRIOR",    null);
        attr(r, "PRMREDOND",   p.getPrmredond());
        attr(r, "PRMREPITE",   p.getPrmrepite());
        attr(r, "PRMTIPDESC",  p.getPrmtipdesc());
        attr(r, "PRMTIPDUR",   p.getPrmtipdur());
        attr(r, "PRMTIPEJEC",  p.getPrmtipejec());
        attr(r, "PRMTIPORIG",  p.getPrmtiporig());
        attr(r, "TPRMCODE",    p.getTprmcode());
        attr(r, "UACODE",      p.getUacode());
        return r;
    }

    private Element recargaRegla(Document doc, SPFRegla rg) {
        Element r = doc.createElement("r");
        attr(r, "ACCCODE",   rg.getAcccode());
        attr(r, "PRMCODE",   rg.getPrmcode());
        attr(r, "REGCORR",   rg.getRegcorr());
        attr(r, "REGOPCION", rg.getRegopcion());
        attr(r, "REGTIPO",   rg.getRegtipo());
        return r;
    }

    private Element recargaCondicion(Document doc, SPFCondicionAccion c) {
        Element r = doc.createElement("r");
        attr(r, "CONDCORR",   c.getCondcorr());
        attr(r, "CONDOPER",   c.getCondoper());
        attr(r, "CONDVALOR",  c.getCondvalor());
        attr(r, "CONDVARIAB", c.getCondvariab());
        attr(r, "PRMCODE",    c.getPrmcode());
        attr(r, "REGCORR",    c.getRegcorr());
        return r;
    }

    private Element recargaListCond(Document doc, SPFListCond lc) {
        Element r = doc.createElement("r");
        attr(r, "CONDCORR",  lc.getCondcorr());
        attr(r, "PLISCODE",  lc.getPliscode());
        attr(r, "PRMCODE",   lc.getPrmcode());
        attr(r, "REGCORR",   lc.getRegcorr());
        return r;
    }

    private Element recargaHorario(Document doc, SPFHorario h) {
        Element r = doc.createElement("r");
        attr(r, "DHORCORR",   h.getDhorcorr());

        String hdesde = "";
        if (h.getDhordesde() != null)
            hdesde = UtilsString.getStrHourFormat_HH_mm_ss(h.getDhordesde());
        attr(r, "DHORDESDE",  hdesde);

        String hhasta = "";
        if (h.getDhorhasta() != null)
            hhasta = UtilsString.getStrHourFormat_HH_mm_ss(h.getDhorhasta());

        attr(r, "DHORDIA",    h.getDhordia());
        attr(r, "DHORHASTA",  hhasta);
        attr(r, "DHORPER",    h.getDhorper());
        attr(r, "DHORTIPO",   h.getDhortipo());
        attr(r, "PRMCODE",    h.getPrmcode());
        return r;
    }

    private Element recargaProrrateo(Document doc, SPFProrateo p) {
        Element r = doc.createElement("r");
        attr(r, "PRMCODE",    p.getPrmcode());
        attr(r, "PRTCORR",    p.getPrtcorr());
        attr(r, "PRTOPER",    p.getPrtoper());
        attr(r, "PRTPDESC",   p.getPrtpdesc());
        attr(r, "PRTVALDESC", p.getPrtvaldesc());
        attr(r, "PRTVALOR",   p.getPrtvalor());
        attr(r, "PRTVARIAB",  p.getPrtvariab());
        return r;
    }

    private Element recargaProrateoDet(Document doc, SPFProrateoDet pd) {
        Element r = doc.createElement("r");
        attr(r, "PRMCODE",   pd.getPrmcode());
        attr(r, "PRTCODVAR", pd.getPrtcodvar());
        attr(r, "PRTCORR",   pd.getPrtcorr());
        return r;
    }

    private Element recargaParametro(Document doc, SPFParametro p) {
        Element r = doc.createElement("r");
        attr(r, "PARCODE",  p.getParcode());
        attr(r, "PARVALOR", p.getParvalor());
        return r;
    }

    private Element recargaAccion(Document doc, SPFModAccion a) {
        Element r = doc.createElement("r");
        attr(r, "ACCCODE",    a.getAcccode());
        attr(r, "ACCDISPLAY", a.getAccdisplay());
        return r;
    }

    private Element recargaListaVal(Document doc, SPFListaVal lv) {
        Element r = doc.createElement("r");
        attr(r, "LISCORR",     lv.getLiscorr());
        attr(r, "LISESTADO",   lv.getLisestado());
        attr(r, "LISTIPO",     lv.getListipo());
        attr(r, "LISVARCODE",  lv.getLisvarcode());
        attr(r, "LISVARRANGO", lv.getLisvarrango());
        attr(r, "LISVARVALOR", lv.getLisvarvalor());
        attr(r, "LISVARVALUN", lv.getLisvarvalun());
        return r;
    }

    private Element recargaListaDet(Document doc, SPFListaDet ld) {
        Element r = doc.createElement("r");
        attr(r, "LISCORR",      ld.getLiscorr());
        attr(r, "DLISCODE",     ld.getDliscode());
        if (StringUtils.hasLength(ld.getLisvarvalor()) && StringUtils.hasLength(ld.getLisvarvalor().trim()))
            attr(r, "LISVARVALOR",  ld.getLisvarvalor());
        attr(r, "DLISVALOR",    ld.getDlisvalor());
        return r;
    }

    private Element recargaListaDetRango(Document doc, SPFListaDetRango ld) {
        Element r = doc.createElement("r");
        attr(r, "DLISCODE",  ld.getDliscode());
        attr(r, "DLISDESDE", ld.getDlisdesde());
        attr(r, "DLISHASTA", ld.getDlishasta());
        attr(r, "DLISVALOR", ld.getDlisvalor());
        attr(r, "LISCORR",   ld.getLiscorr());
        return r;
    }

    private Element recargaTipoCupon(Document doc, SPFTipoCupon tc) {
        Element r = doc.createElement("r");
        attr(r, "PRMCODUSR",  tc.getPrmcodusr());
        attr(r, "TCSCODE", tc.getTcscode());

        String tcsdesde = "";
        if (tc.getTcsdesde() != null)
            tcsdesde = UtilsString.getStrDateFormat_dd_MM_yyyy(tc.getTcsdesde());
        attr(r, "TCSDESDE", tcsdesde);

        String tcshasta = "";
        if (tc.getTcshasta() != null)
            tcshasta = UtilsString.getStrDateFormat_dd_MM_yyyy(tc.getTcshasta());
        attr(r, "TCSHASTA", tcshasta);

        attr(r, "TCSNDIASVIG",   tc.getTcsndiasvig());
        attr(r, "TCSORIG",   tc.getTcsorig());
        attr(r, "TCSTEXT",   tc.getTcstext());
        attr(r, "TCSTIPFIS",   tc.getTcstipfis());
        attr(r, "TCSTIPORT",   tc.getTcstiport());
        return r;
    }

//    private Element recargaValRangoSrx(Document doc, SPFPromoXml.ValRangoSrx v) {
//        Element r = doc.createElement("r");
//        attr(r, "PDESC",   v.getPDesc());
//        attr(r, "PRECIO",  v.getPrecio());
//        return r;
//    }

    // ── Utilidades ───────────────────────────────────────────────────────────

    /** Agrega una sección con N elementos <r>, o vacía si la lista está vacía. */
    private <T> void appendSimpleSection(Document doc, Element root,
                                         String sectionName,
                                         List<T> items,
                                         RowMapper<T> mapper) {
        Element section = doc.createElement(sectionName);
        if (items != null) {
            for (T item : items) {
                section.appendChild(mapper.map(doc, item));
            }
        }
        root.appendChild(section);
    }

    /** Agrega una sección vacía (sin hijos). */
    private void appendEmpty(Document doc, Element root, String name) {
        root.appendChild(doc.createElement(name));
    }

    /** Establece un atributo; si el valor es null usa cadena vacía. */
    private void attr(Element el, String name, String value) {
        el.setAttribute(name, value != null ? value : "");
    }

    private Document createDocument() throws Exception {
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
        DocumentBuilder db = dbf.newDocumentBuilder();
        return db.newDocument();
    }

    private String toXmlString(Document doc) throws Exception {
        TransformerFactory tf = TransformerFactory.newInstance();
        Transformer transformer = tf.newTransformer();
        transformer.setOutputProperty(OutputKeys.ENCODING, "ISO-8859-1");
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no");

        StringWriter sw = new StringWriter();
        transformer.transform(new DOMSource(doc), new StreamResult(sw));
        return sw.toString();
    }

    /** Interfaz funcional para mapear un objeto de modelo a un Element DOM. */
    @FunctionalInterface
    private interface RowMapper<T> {
        Element map(Document doc, T item);
    }

    @Autowired
    public void setPromotionDAO(PromocionDAO promotionDAO) {
        this.promotionDAO = promotionDAO;
    }

    @Autowired
    public void setReglaDAO(ReglaDAO reglaDAO) {
        this.reglaDAO = reglaDAO;
    }

    @Autowired
    public void setSpfCondicionAccionDAO(SPFCondicionAccionDAO spfCondicionAccionDAO) {
        this.spfCondicionAccionDAO = spfCondicionAccionDAO;
    }

    @Autowired
    public void setListaAsociadaDAO(ListaAsociadaDAO listaAsociadaDAO) {
        this.listaAsociadaDAO = listaAsociadaDAO;
    }

    @Autowired
    public void setHorarioDAO(HorarioDAO horarioDAO) {
        this.horarioDAO = horarioDAO;
    }

    @Autowired
    public void setProrrateoDAO(ProrrateoDAO prorrateoDAO) {
        this.prorrateoDAO = prorrateoDAO;
    }

    @Autowired
    public void setProrrateoDetDAO(ProrrateoDetDAO prorrateoDetDAO) {
        this.prorrateoDetDAO = prorrateoDetDAO;
    }

    @Autowired
    public void setSpfListaValDAO(ListaValDAO spfListaValDAO) {
        this.spfListaValDAO = spfListaValDAO;
    }

    @Autowired
    public void setListaDetDAO(ListaDetDAO listaDetDAO) {
        this.listaDetDAO = listaDetDAO;
    }

    @Autowired
    public void setParametroDAO(ParametroDAO parametroDAO) {
        this.parametroDAO = parametroDAO;
    }

    @Autowired
    public void setAtributoDAO(AtributoDAO atributoDAO) {
        this.atributoDAO = atributoDAO;
    }

    @Autowired
    public void setTipoCuponDAO(TipoCuponDAO tipoCuponDAO) {
        this.tipoCuponDAO = tipoCuponDAO;
    }

    @Autowired
    public void setModAccionDAO(ModAccionDAO modAccionDAO) {
        this.modAccionDAO = modAccionDAO;
    }

    @Autowired
    public void setEnvioPromDAO(EnvioPromDAO envioPromDAO) {
        this.envioPromDAO = envioPromDAO;
    }
}

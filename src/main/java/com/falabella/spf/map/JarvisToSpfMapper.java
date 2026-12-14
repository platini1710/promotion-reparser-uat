package com.falabella.spf.map;

import com.falabella.spf.constants.Constants;
import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.logger.LoggerService;
import com.falabella.spf.logger.PubSubLog;
import com.falabella.spf.model.*;
import com.falabella.spf.model.jarvis.*;
import com.falabella.spf.services.CustomerSegmentRestClient;
import com.falabella.spf.services.MappingRestClient;
import com.falabella.spf.services.PubSub;
import com.falabella.spf.services.brand.BrandLookupResult;
import com.falabella.spf.services.brand.FapeBrandLookupService;
import lombok.SneakyThrows;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;


import static com.falabella.spf.constants.Constants.*;
import static com.falabella.spf.constants.Constants.FAPE_PAYMENT_CLIENT_TYPES;

/**
 * Se encarga de convertir una promoción Jarvis a una promoción SPF.
 * Utiliza los archivos JSON que contienen los atributos de Jarvis para
 * identificar las variables y reglas que se
 * deben crear.
 * <p>
 * Los archivos JSON de atributos Jarvis se utilizan para identificar el
 * artributo dependiendo de la unidad de negocio
 * y ambiente. Una vez identificado el atributo se utiliza el archivo
 * "jarvis-spf-map.json" para obtener el atributo o
 * regla equivalente en SPF.
 * <p>
 * Dado que la conversión de Jarvis a SPF no es lineal y tiene muchas
 * variaciones, la mayor parte del mapeo queda en la
 * lógica del programa.
 */
@Component
public class JarvisToSpfMapper {

    private final static Logger logger = LogManager.getLogger(JarvisToSpfMapper.class);

    private final static LoggerService loggerService = new LoggerService();

    @Value("${import.promotion.origin:T}")
    private String origin;

    @Value("${import.promotion.user-code:admin}")
    private String userCode;

    @Value("${import.promotion.access-unit:tienda}")
    private String uacode;

    @Value("${import.promotion.period-type:R}")
    private String periodType;

    @Value("${import.promotion.type:IMP}")
    private String promotionType;

    @Value("${import.promotion.enable-system-updated-events:true}")
    private String enableSystemUpdatedEvents;

    private JarvisAttributeHelper jarvisAttributeHelper;
    private JarvisToSpfMappingHelper jarvisToSpfMappingHelper;
    private SPFMappingHelper spfMappingHelper;
    private MappingRestClient mappingRestClient;
    private CustomerSegmentRestClient customerSegmentRestClient;
    private Datasource datasource;
    private PubSub pubSub;
    private FapeBrandLookupService fapeBrandLookupService;

    public static String findPromoTypeByFlags(List<String> customFlags, Map<String, String> promoTypeMap) {
        for (int i = customFlags.size() - 1; i >= 0; i--) {
            String flag = customFlags.get(i);
            if (promoTypeMap.containsKey(flag.toLowerCase())) {
                return promoTypeMap.get(flag.toLowerCase());
            }
        }
        return null;
    }

    public List<SPFPromocion> mapToSpf(List<Promotion> jarvisPromotions, String eventType) {
        List<SPFPromocion> spfPromociones = new ArrayList<SPFPromocion>();
        if (jarvisPromotions == null || jarvisPromotions.isEmpty())
            return spfPromociones;

        for (Promotion jarvisPromotion : jarvisPromotions) {
            try {
                String seller = jarvisToSpfMappingHelper.getSellerKey(jarvisPromotion);
                if(seller.equalsIgnoreCase(FAPE)) {
                    List<String> customFlags = jarvisPromotion.getCustomFlags().getValue().getMultiValue();
                    if(!customFlags.contains("FAPETEST")) {
                        loggerService.logWarning("Ignoring FAPE Promotion, Only allowing type 'FAPETEST");
                        continue;
                    }
                }
                if (!jarvisToSpfMappingHelper.ignorePromotion(jarvisPromotion, seller, enableSystemUpdatedEvents))
                    spfPromociones.add(mapToSpf(jarvisPromotion, seller, eventType));
            } catch (Exception ex) {
                logger.error(ex.getMessage());
                ex.printStackTrace();
            }
        }

        return spfPromociones;
    }

    public SPFPromocion mapToSpf(Promotion jarvisPromotion, String seller, String eventType) throws Exception {
        SPFPromocion spfPromocion = new SPFPromocion();

        String promotionUserCode = switch (seller.toUpperCase()) {
            case "FACL" -> "15543302";
            case "FACO" -> "1071168491";
            default     -> userCode;
        };


        spfPromocion.setSellerAlias(seller);
        spfPromocion.setJarvisId(jarvisPromotion.getId());
        spfPromocion.setTenant(jarvisPromotion.getTenant());
        spfPromocion.setCtlcode("1");
        spfPromocion.setPrmfechamod(jarvisPromotion.getUpdatedAt());

        spfPromocion.setPrmnomb("FACL".equalsIgnoreCase(seller)
                ? "[NO_SEND] " + jarvisPromotion.getName()
                : jarvisPromotion.getName());

        spfPromocion.setPrmfdesde(jarvisPromotion.getStartDate());
        spfPromocion.setPrmfhasta(jarvisPromotion.getEndDate());
        spfPromocion.setPrmtiporig(origin);
        spfPromocion.setPrmtipejec(Boolean.TRUE.equals(jarvisPromotion.isHasCoupons()) ? "F" : "I");
        spfPromocion.setPrmevalobj("N");
        spfPromocion.setPrmdescrip(jarvisPromotion.getDescription());
        spfPromocion.setPrmobjetivo(jarvisPromotion.getDescription());
        spfPromocion.setUsucode(promotionUserCode);
        spfPromocion.setPrmarea("N");
        spfPromocion.setUacode(uacode);
        spfPromocion.setPrmtipdur(periodType);
        spfPromocion.setPrmredond("0");
        spfPromocion.setPrmopconben("N");
        spfPromocion.setPrmusumod(promotionUserCode);
        spfPromocion.setPrmpreafec("0");
        spfPromocion.setPrmsimula("N");
        String promotionStatus = eventType.equalsIgnoreCase(PUBLISHED) ? "V" : "I";
        spfPromocion.setPrmestado(promotionStatus);
        spfPromocion.setJarvisPanguiCode(jarvisPromotion.getPanguiCode());
        spfPromocion.setJarvisPanguiUserCode(jarvisPromotion.getPanguiUserCode());
        String panguiCode = spfPromocion.getJarvisPanguiCode();
        String panguiUsrCode = spfPromocion.getJarvisPanguiUserCode();
        String promoId = spfPromocion.getJarvisId();

        loggerService.logPromotionData(panguiCode, panguiUsrCode, promoId, seller);
        PubSubLog pubSubLog = loggerService.getContext(EVENT_RECEIVED);
        if (panguiCode != null && panguiUsrCode != null) {
            String pubSubLogStr = loggerService.writeAsString(pubSubLog);
            pubSub.postEvent(pubSubLogStr);
        }

        try {
            spfPromocion.setPrmprior(jarvisPromotion.getStackability().getPriority().intValue());
        } catch (Exception ex) {
            spfPromocion.setPrmprior(2);
        }

        try {
            spfPromocion.setPrmtipdesc(getProration(jarvisPromotion.getProration().getValue(), seller));
        } catch (Exception ex) {
            // Para FAPE, cuando no hay proration definido (por defecto), usar PANGUI_AUTOMATIC_PRORATE
            if (FAPE.equalsIgnoreCase(seller)) {
                spfPromocion.setPrmtipdesc(PANGUI_AUTOMATIC_PRORATE);
            } else {
                spfPromocion.setPrmtipdesc("N");
            }
        }

        try {
            spfPromocion.setPrmacum(getStackabilityType(jarvisPromotion.getStackability()));
        } catch (Exception ex) {
            logger.error("Error in mapToSpf(...) - getStackabilityType", ex.getMessage());
        }

        try {
            spfPromocion.setPrmrepite(String.valueOf(jarvisPromotion.getRedemptionLimits().getUsageLimitPerOrder()));
        } catch (Exception ex) {
            logger.error("Error in mapToSpf(...) - getUsageLimitPerOrder", ex.getMessage());
        }


        // is it BXGY ?
        boolean isFakeBXGY = false;
        boolean isBXGY = isBXGY(jarvisPromotion.getActions().getOffers().getRules(), seller);
        String spfBXGYQty = "";
        if (isBXGY) {
            String qtyToDiscount = getAttributeValueFromRulesAsSingleValue(ATTRIBUTE_QTYTODISCOUNT,
                    jarvisPromotion.getActions().getRuleset().getRules(), seller);
            String qtyToBuy = getAttributeValueFromRulesAsSingleValue(ATTRIBUTE_QTYTOBUY,
                    jarvisPromotion.getConditions().getRuleset().getRules(), seller);
            qtyToDiscount = qtyToDiscount == null ? "1" : qtyToDiscount;
            qtyToBuy = qtyToBuy == null ? "1" : qtyToBuy;
            isFakeBXGY = isFakeBXGY(jarvisPromotion, seller);
            if (isFakeBXGY)
                isBXGY = false;
            else
                spfBXGYQty = String.valueOf(Integer.parseInt(qtyToDiscount) + Integer.parseInt(qtyToBuy));
        }

        // condiciones
        List<SPFRegla> spfCondiciones = mapConditions(jarvisPromotion, spfPromocion, seller, isBXGY, spfBXGYQty);
        spfPromocion.getReglas().addAll(spfCondiciones);

        // beneficios
        List<SPFRegla> spfBeneficios = mapActions(jarvisPromotion, seller, isFakeBXGY);
        spfPromocion.getReglas().addAll(spfBeneficios);

        // horarios
        mapRecurrence(jarvisPromotion, spfPromocion);

        // ajustes
        settingsv2(jarvisPromotion, spfPromocion);

        // promotionType
        if (TOPE.equalsIgnoreCase(seller)) {
            List<String> customFlags = jarvisPromotion.getCustomFlags().getValue().getMultiValue();
            String promoType = findPromoTypeByFlags(customFlags, Constants.TOPE_PROMOTION_TYPES);
            if (promoType != null) {
                spfPromocion.setTprmcode(promoType);
            } else if (spfPromocion.getTprmcode() == null || spfPromocion.getTprmcode().isEmpty()) {
                spfPromocion.setTprmcode("C");
            }
        } else if (FACL.equalsIgnoreCase(seller)) {
            List<String> customFlags = jarvisPromotion.getCustomFlags().getValue().getMultiValue();
            String promoType = findPromoTypeByFlags(customFlags, Constants.FACL_PROMOTION_TYPES);
            if (promoType != null) {
                spfPromocion.setTprmcode(promoType);
            } else if (spfPromocion.getTprmcode() == null || spfPromocion.getTprmcode().isEmpty()) {
                spfPromocion.setTprmcode("103");
            }
        } else if (FAPE.equalsIgnoreCase(seller)) {
            List<String> customFlags = jarvisPromotion.getCustomFlags().getValue().getMultiValue();
            String promoType = findPromoTypeByFlags(customFlags, Constants.FAPE_PROMOTION_TYPES);
            if (promoType != null) {
                spfPromocion.setTprmcode(promoType);
            } else if (spfPromocion.getTprmcode() == null || spfPromocion.getTprmcode().isEmpty()) {
                spfPromocion.setTprmcode("102");
            }
        }
        else if (TOCL.equalsIgnoreCase(seller)) {
            List<String> customFlags = jarvisPromotion.getCustomFlags().getValue().getMultiValue();
            String promoType = findPromoTypeByFlags(customFlags, Constants.TOCL_PROMOTION_TYPES);
            if (promoType != null) {
                spfPromocion.setTprmcode(promoType);
            } else if (spfPromocion.getTprmcode() == null || spfPromocion.getTprmcode().isEmpty()) {
                spfPromocion.setTprmcode("101");
            }
        } else if (FACO.equalsIgnoreCase(seller)) {
            List<String> customFlags = jarvisPromotion.getCustomFlags().getValue().getMultiValue();
            String promoType = findPromoTypeByFlags(customFlags, Constants.FACO_PROMOTION_TYPES);

            if (promoType != null) {
                spfPromocion.setTprmcode(promoType);
            } else if (spfPromocion.getTprmcode() == null || spfPromocion.getTprmcode().isEmpty()) {
                spfPromocion.setTprmcode("102");
            }
        } else {
            spfPromocion.setTprmcode(promotionType);
        }

        return spfPromocion;
    }

    private List<SPFRegla> mapConditions(Promotion jarvisPromotion, SPFPromocion spfPromocion, String seller, boolean isBXGY,
                                         String spfConditionQty) throws Exception {
        List<SPFRegla> spfConditionRules;

        Boolean isORRule = jarvisPromotion.getConditions().getRuleset().getOperator().equalsIgnoreCase("OR");
        spfConditionRules = mapConditions(jarvisPromotion.getConditions().getRuleset().getRules(), seller, isBXGY,
                spfConditionQty, false, null, isORRule);
        spfConditionRules = combineDuplicateConditionRules(spfConditionRules);

        mapExclusions(jarvisPromotion.getConditions().getExclusions().getRules(), spfConditionRules, seller);

        // stores
        if (jarvisPromotion.getStores() != null && jarvisPromotion.getStores().getValue() != null) {
            if (jarvisPromotion.getStores().getValue().getSingleValue() != null
                    || (jarvisPromotion.getStores().getValue().getMultiValue() != null
                    && jarvisPromotion.getStores().getValue().getMultiValue().size() > 0)) {
                SPFRegla spfRule = new SPFRegla(COMPLIES_HEADER, PANGUI_CONDITION_TYPE);
                List<SPFCondicionAccion> spfStoreConditions = getClauses(jarvisPromotion.getStores(), seller, false, 0);
                spfRule.setCondiciones(spfStoreConditions);
                spfConditionRules.add(spfRule);
            }
        }

        // payment type
        if (hasPaymentType(jarvisPromotion.getConditions(), seller)) {
            List<String> paymentOptionValueList = getAttributeValueFromRulesAsMultiValue(ATTRIBUTE_PAYMENT_OPTION,
                    jarvisPromotion.getConditions().getRuleset().getRules(), seller);
            List<String> paymentIssuerNameList = getAttributeValueFromRulesAsMultiValue(ATTRIBUTE_PAYMENT_ISSUER,
                    jarvisPromotion.getConditions().getRuleset().getRules(), seller);
            String amount = "";

            if (TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller)) {
                if (paymentOptionValueList != null && paymentOptionValueList.contains(PINPAD_CARD)) {
                    if (paymentIssuerNameList != null && (paymentIssuerNameList.contains(CMR_CREDIT_CARD)
                            || paymentIssuerNameList.contains(BANCO_FALABELLA_DEBIT_CARD))) {
                        SPFRegla spfRegla = new SPFRegla(COMPLIES_HEADER, PANGUI_CONDITION_TYPE);
                        spfConditionRules.add(spfRegla);
                        SPFCondicionAccion customerTypeClause = new SPFCondicionAccion();
                        customerTypeClause.setCondvariab(CUSTOMER_TYPE);
                        customerTypeClause.setCondoper(IN);
                        customerTypeClause.setCondvalor(String.join(",", TOPE_PAYMENT_CLIENT_TYPES));
                        customerTypeClause.setCondtipval(spfMappingHelper.getAttributeDataType(CUSTOMER_TYPE, seller));
                        spfRegla.setCondiciones(Arrays.asList(customerTypeClause));
                        SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
                        customerTypeClause.setLista(spfListaAsociada);
                        spfListaAsociada.setCodigos(TOPE_PAYMENT_CLIENT_TYPES);

                        if (TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller) || FACO.equalsIgnoreCase(seller)) {
                            spfPromocion.setTprmcode("O");
                        }
                    }
                }
            } else if (FAPE.equalsIgnoreCase(seller)) {
                if (paymentOptionValueList != null && paymentOptionValueList.contains(PINPAD_CARD)) {
                    if (paymentIssuerNameList != null && (paymentIssuerNameList.contains(CMR_CREDIT_CARD)
                            || paymentIssuerNameList.contains(BANCO_FALABELLA_DEBIT_CARD))) {
                        //SPFRegla spfRegla = new SPFRegla(COMPLIES_HEADER, PANGUI_CONDITION_TYPE);
                        SPFRegla spfRegla = new SPFRegla(CUSTOMER_COMPLIES_HEADER, PANGUI_CONDITION_TYPE);                        
                        spfConditionRules.add(spfRegla);
                        SPFCondicionAccion customerTypeClause = new SPFCondicionAccion();
                        customerTypeClause.setCondvariab(CUSTOMER_TYPE);
                        customerTypeClause.setCondoper(IN);
                        customerTypeClause.setCondvalor(String.join(",", FAPE_PAYMENT_CLIENT_TYPES));
                        customerTypeClause.setCondtipval(spfMappingHelper.getAttributeDataType(CUSTOMER_TYPE, seller));
                        spfRegla.setCondiciones(Arrays.asList(customerTypeClause));
                        SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
                        customerTypeClause.setLista(spfListaAsociada);
                        spfListaAsociada.setCodigos(FAPE_PAYMENT_CLIENT_TYPES);
                    }
                }
            } else {
                SPFPaymentTypeWrapper spfPaymentTypeWrapper = PaymentMappingHelper
                        .mapPaymentType(paymentOptionValueList, paymentIssuerNameList, seller);
                SPFRegla spfRule = new SPFRegla(PAYMENT_COMPLIES_HEADER, PANGUI_CONDITION_TYPE);
                spfConditionRules.add(spfRule);
                if (spfPaymentTypeWrapper.getPaymentTypeList() != null
                        || spfPaymentTypeWrapper.getPaymentTypeList().size() > 0) {
                    SPFCondicionAccion paymentTypeClause = new SPFCondicionAccion();
                    paymentTypeClause.setCondvariab(PAYMENT_TYPE);
                    paymentTypeClause.setCondtipval(spfMappingHelper.getAttributeDataType(PAYMENT_TYPE, seller));
                    if (spfPaymentTypeWrapper.getPaymentTypeList().size() == 1) {
                        paymentTypeClause.setCondvalor(spfPaymentTypeWrapper.getPaymentTypeList().get(0));
                        paymentTypeClause.setCondoper(EQUAL_TO);
                    } else {
                        SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
                        spfListaAsociada.setCodigos(spfPaymentTypeWrapper.getPaymentTypeList());
                        paymentTypeClause.setLista(spfListaAsociada);
                        String str = "";
                        for (String spfPaymentType : spfPaymentTypeWrapper.getPaymentTypeList()) {
                            if (str.length() > 0)
                                str += ",";
                            str += spfPaymentType;
                        }
                        paymentTypeClause.setCondvalor(str);
                        paymentTypeClause.setCondoper(IN); // TODO get operator
                    }
                    spfRule.getCondiciones().add(paymentTypeClause);
                }
                if (spfPaymentTypeWrapper.getSubPaymentTypeList() != null
                        && spfPaymentTypeWrapper.getSubPaymentTypeList().size() > 0) {
                    SPFCondicionAccion paymentSubTypeClause = new SPFCondicionAccion();
                    paymentSubTypeClause.setCondvariab(PAYMENT_SUBTYPE);
                    paymentSubTypeClause.setCondtipval(spfMappingHelper.getAttributeDataType(PAYMENT_SUBTYPE, seller));
                    if (spfPaymentTypeWrapper.getSubPaymentTypeList().size() == 1) {
                        paymentSubTypeClause.setCondvalor(spfPaymentTypeWrapper.getSubPaymentTypeList().get(0));
                        paymentSubTypeClause.setCondoper(EQUAL_TO);
                    } else {
                        SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
                        spfListaAsociada.setCodigos(spfPaymentTypeWrapper.getSubPaymentTypeList());
                        paymentSubTypeClause.setLista(spfListaAsociada);
                        String str = "";
                        for (String spfSubPaymentType : spfPaymentTypeWrapper.getSubPaymentTypeList()) {
                            if (str.length() > 0)
                                str += ",";
                            str += spfSubPaymentType;
                        }
                        paymentSubTypeClause.setCondvalor(str);
                        paymentSubTypeClause.setCondoper(IN); // TODO get operator
                    }
                    spfRule.getCondiciones().add(paymentSubTypeClause);
                }
            }
        }

        return spfConditionRules;
    }
    private void mapExclusions(List<Rule> jarvisRules, List<SPFRegla> spfRules, String seller) {
        if (jarvisRules == null || spfRules == null)
            return;
        for (Rule jarvisRule : jarvisRules) {
            try {
                if (jarvisRule instanceof SingleRule) {
                    List<SPFCondicionAccion> clauses = getClauses((SingleRule) jarvisRule, seller, true, 0);
                    if (clauses != null) {
                        for (SPFRegla spfRule : spfRules) {
                            if (spfMappingHelper.isItemCondition(spfRule.getAcccode())) {
                                spfRule.getCondiciones().addAll(clauses);
                            }
                        }
                    }
                } else {
                    mapExclusions(getAsRuleList((MultiRule) jarvisRule), spfRules, seller);
                }
            } catch (Exception ex) {
                logger.error("Error in mapConditions(...)" + ex.getMessage());
            }
        }

    }

    private List<SPFRegla> mapConditions(List<Rule> rules, String seller, boolean isBXGY, String spfQtyCondicion,
                                         boolean isExclusion, List<SPFCondicionAccion> lostSpfClauses, boolean isOrRule) throws Exception {
        List<SPFRegla> spfCondiciones = new ArrayList<SPFRegla>();
        if (rules == null || rules.size() == 0)
            return spfCondiciones;

        String spfConditionCode = "";
        List<SPFCondicionAccion> spfClauses = new ArrayList<SPFCondicionAccion>();

        for (int ruleIndex = 0; ruleIndex < rules.size(); ruleIndex++) {
            Rule jarvisRule = rules.get(ruleIndex);
            try {
                if (jarvisRule instanceof SingleRule) {
                    if (spfConditionCode == null || spfConditionCode.length() == 0 || PRODUCT_CONDITION_CODES.contains(spfConditionCode)) {
                        spfConditionCode = getConditionCode((SingleRule) jarvisRule, seller, spfConditionCode);
                    }
                    int parenthesisLogicCode = isOrRule ?
                            (ruleIndex == 0 ? 1 : (ruleIndex == rules.size() - 1 ? 2 : 3))
                            : 0;
                    List<SPFCondicionAccion> spfClausesTmp = getClauses((SingleRule) jarvisRule, seller, isExclusion, parenthesisLogicCode);
                    if (!ignoreClauses(spfClausesTmp, seller))
                        spfClauses.addAll(spfClausesTmp);
                } else {
                    List<SPFRegla> spfCondiciones2;
                    Boolean isSubOrRule = jarvisRule.getOperator().equalsIgnoreCase("OR");

                    if (StringUtils.hasLength(spfConditionCode))
                        spfCondiciones2 = mapConditions(getAsRuleList((MultiRule) jarvisRule), seller, isBXGY,
                                spfQtyCondicion, isExclusion, null, isSubOrRule);
                    else
                        spfCondiciones2 = mapConditions(getAsRuleList((MultiRule) jarvisRule), seller, isBXGY,
                                spfQtyCondicion, isExclusion, spfClauses, isSubOrRule);
                    if (spfCondiciones2 != null && spfCondiciones2.size() > 0)
                        spfCondiciones.addAll(spfCondiciones2);
                }
            } catch (Exception ex) {
                logger.error("Error in mapConditions(...) iteration " + ex.getMessage());
            }
        }

        if (!CollectionUtils.isEmpty(lostSpfClauses))
            spfClauses.addAll(lostSpfClauses);

        // make spf condition
        if (spfConditionCode != null) {
            SPFRegla spfCondition = new SPFRegla();
            spfCondition.setRegtipo("C");
            spfCondition.setAcccode(spfConditionCode);

            if (spfClauses != null && spfClauses.size() > 0) {
                // when isBXGY replace qty in condition. Quantity is handled differently in
                // jarvis than how it is handled in spf
                if (isBXGY && (spfConditionCode.equals(ITEM_EXISTS_HEADER) || spfConditionCode.equals(FOR_EVERY_ITEM_HEADER))) {
                    for (SPFCondicionAccion spfClause : spfClauses) {
                        if (QUANTITY.equals(spfClause.getCondvariab())) {
                            spfClause.setCondvalor(spfQtyCondicion);
                            break;
                        }
                    }
                }
                spfCondition.setCondiciones(spfClauses);

                // TOPE y FAPE - pero para FAPE >= con monto se trata como MontoMinimo, no RangoMontoCant
                if ((TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller) || FAPE.equalsIgnoreCase(seller)) && spfConditionCode.equalsIgnoreCase(RANGE_AMOUNT_QUANTITY_HEADER)) {
                    String accCode = ITEM_EXISTS_HEADER;
                    List<SPFCondicionAccion> conditionClauses = new ArrayList<SPFCondicionAccion>();
                    for (SPFCondicionAccion clause : spfClauses) {
                        if (spfMappingHelper.isHierarchyClause(clause.getCondvariab())) {
                            accCode = FOR_EVERY_ITEM_HEADER;
                        }
                        if (spfMappingHelper.isItemClause(clause.getCondvariab())) {
                            conditionClauses.add(clause);
                        }
                    }
                    SPFRegla spfRegla = new SPFRegla(accCode, "C");
                    spfRegla.setCondiciones(conditionClauses);
                    spfCondiciones.add(spfRegla);
                }
            }

            spfCondiciones.add(spfCondition);
        }

        return spfCondiciones;
    }

    private List<SPFRegla> mapActions(Promotion jarvisPromotion, String seller, boolean isFakeBXGY) throws Exception {

        Boolean isFinalDiscount = "Final Discount".equals(jarvisPromotion.getStackability().getType());
        List<SPFRegla> spfBeneficios = new ArrayList<SPFRegla>();

        String spfActionCode = getSpfActionCode(jarvisPromotion, seller, isFakeBXGY);
        String discountValue = getDiscountValue(jarvisPromotion.getActions().getOffers(), seller);
        String discountType = getSpfDiscountType(jarvisPromotion.getActions().getOffers(), seller, isFinalDiscount);

        String qtyToDiscount = getAttributeValueFromRulesAsSingleValue("promotion.item.qtyToDiscount",
                jarvisPromotion.getActions().getRuleset().getRules(), seller);

        String priceType = getAttributeValueFromRulesAsSingleValue("pricing.item.priceType",
                jarvisPromotion.getActions().getRuleset().getRules(), seller);

        String maxDiscount = getAttributeValueFromRulesAsSingleValue("promotion.offer.maxDiscount",
                jarvisPromotion.getActions().getOffers().getRules(), seller);

        if ("ComboCondiciones".equals(spfActionCode)) {
            discountType = "subtotal";
        }

        SPFRegla spfAction = new SPFRegla(spfActionCode, "B");
        spfAction.setAcccode(spfActionCode);
        spfBeneficios.add(spfAction);

        List<SPFCondicionAccion> spfClauses = new ArrayList<SPFCondicionAccion>();
        spfAction.setCondiciones(spfClauses);

        // items o jerarquías en el beneficio.
        List<SPFCondicionAccion> tmpClauses = null;
        List<SPFCondicionAccion> spfItemClauses = new ArrayList<SPFCondicionAccion>();
        if (isFakeBXGY && ("DescuentoItems".equals(spfActionCode) || "DescuentoACondicion".equals(spfActionCode))) {
            for (Rule jarvisRule : jarvisPromotion.getActions().getRuleset().getRules()) {
                if (jarvisRule instanceof SingleRule) {
                    tmpClauses = getClauses((SingleRule) jarvisRule, seller, false, 0);
                    if (tmpClauses != null && tmpClauses.size() > 0
                            && spfMappingHelper.isItemClause(tmpClauses.get(0).getCondvariab())) {
                        spfItemClauses.addAll(tmpClauses);
                    }
                } else if (jarvisRule instanceof MultiRule) {
                    for (Rule jarvisRule2 : ((MultiRule) jarvisRule).getRules()) {
                        tmpClauses = getClauses((SingleRule) jarvisRule2, seller, false, 0);
                        if (tmpClauses != null && tmpClauses.size() > 0
                                && spfMappingHelper.isItemClause(tmpClauses.get(0).getCondvariab())) {
                            spfItemClauses.addAll(tmpClauses);
                        }
                    }
                }
            }
            if (spfItemClauses.size() > 0) {
                spfClauses.addAll(spfItemClauses);
            }
        }

        SPFCondicionAccion spfClause = new SPFCondicionAccion();
        spfClause.setCondvariab(discountType);
        spfClause.setCondvalor(discountValue);
        spfClause.setCondoper("=");
        spfClause.setCondtipval(spfMappingHelper.getAttributeDataType(discountType, seller));
        spfAction.getCondiciones().add(spfClause);

        if (spfActionCode.equals("ItemMasBaratoGratis")) {
            spfClause.setCondvariab("cant");
            if (!StringUtils.hasLength(qtyToDiscount))
                spfClause.setCondvalor("1");
            else
                spfClause.setCondvalor(qtyToDiscount);
            spfClause.setCondtipval(spfMappingHelper.getAttributeDataType("cant", seller));
        } else {
            if (qtyToDiscount != null && qtyToDiscount.length() > 0) {
                spfClause = new SPFCondicionAccion();
                spfClause.setCondvariab("cant");
                spfClause.setCondvalor(qtyToDiscount);
                spfClause.setCondoper("=");
                spfClause.setCondtipval(spfMappingHelper.getAttributeDataType("cant", seller));
                spfAction.getCondiciones().add(spfClause);
            }
        }

        if (StringUtils.hasLength(priceType) && !"normal".equals(priceType) && !"cmr".equals(priceType)) {
            throw new Exception("Unknown priceType " + priceType);
        }

        if (StringUtils.hasLength(priceType)) {
            spfClause = new SPFCondicionAccion();
            spfClause.setCondvariab("precio_afecto");
            spfClause.setCondvalor("1");
            spfClause.setCondoper("=");
            spfClause.setCondtipval(spfMappingHelper.getAttributeDataType("precio_afecto", seller));
            spfAction.getCondiciones().add(spfClause);
        } else if (FAPE.equalsIgnoreCase(seller)) {
            // Para FAPE, cuando no hay priceType definido, establecer precio_afecto = 0
            spfClause = new SPFCondicionAccion();
            spfClause.setCondvariab("precio_afecto");
            spfClause.setCondvalor("0");
            spfClause.setCondoper("=");
            spfClause.setCondtipval(spfMappingHelper.getAttributeDataType("precio_afecto", seller));
            spfAction.getCondiciones().add(spfClause);
        }

        if (StringUtils.hasLength(maxDiscount)) {
            spfClause = new SPFCondicionAccion();
            spfClause.setCondvariab("acc_desc_max_regla");
            spfClause.setCondvalor(maxDiscount);
            spfClause.setCondoper("=");
            spfClause.setCondtipval(spfMappingHelper.getAttributeDataType("acc_desc_max_regla", seller));
            spfAction.getCondiciones().add(spfClause);
        }

        // cantidad
        // si es NxM entonces: cantidad = cantidad_condicion - cantidad_accion
        // if (spfActionCode.contains("ItemMasBarato")) {
        // String qtyToDiscount =
        // getAttributeValueFromRules("promotion.item.qtyToDiscount",
        // jarvisPromotion.getActions().getRuleset());
        // String qtyToBuy = getAttributeValueFromRules("promotion.item.qtyToBuy",
        // jarvisPromotion.getConditions().getRuleset());
        //
        // SPFCondicionAccion spfClause = new SPFCondicionAccion();
        // spfClause.setCondvariab("cant");
        // spfClause.setCondvalor(qtyToDiscount);
        // spfClause.setCondoper("=");
        // spfClause.setCondtipval("I");
        // } else {
        //
        // }

        return Arrays.asList(spfAction);
    }

    private void settings(Promotion jarvisPromotion, SPFPromocion spfPromocion) {
        if (jarvisPromotion == null || spfPromocion == null)
            return;

        // descuento a condiciones sin condiciones.
        if (hasAction("DescuentoACondicion", spfPromocion)
                && (hasCondition("MontoMinimo", spfPromocion) || hasCondition("RangoMontoCant", spfPromocion)
                || hasCondition("PorCada", spfPromocion))) {
            // obtengo items o jerarquía
            List<SPFCondicionAccion> clauses = getItemConditionClauses("MontoMinimo", spfPromocion);
            if (clauses == null || clauses.size() == 0)
                clauses = getItemConditionClauses("RangoMontoCant", spfPromocion);
            if (clauses == null || clauses.size() == 0)
                clauses = getItemConditionClauses("PorCada", spfPromocion);
            if (clauses != null) {
                // valido operador in or = para asegurar que no es exclusión
                boolean ignore = false;
                for (SPFCondicionAccion clause : clauses) {
                    if (!"in".equals(clause.getCondoper()) && !"=".equals(clause.getCondoper())) {
                        ignore = true;
                        break;
                    }
                }
                if (!ignore) {
                    // make condition
                    SPFRegla spfRegla = new SPFRegla("ParaTodoItem", "C");
                    spfRegla.setCondiciones(clauses);
                    spfPromocion.getReglas().add(spfRegla);
                }
            }
        }
    }

    private void settingsv2(Promotion jarvisPromotion, SPFPromocion spfPromocion) {
        if (jarvisPromotion == null || spfPromocion == null)
            return;

        // descuento a condiciones sin condiciones.
        if (hasAction("DescuentoACondicion", spfPromocion)) {
            List<SPFCondicionAccion> clauses = getItemActionClauses("DescuentoACondicion", spfPromocion);
            if (!CollectionUtils.isEmpty(clauses)) {
                boolean found = false;
                List<SPFCondicionAccion> conditionClauses = new ArrayList<>();
                for (SPFCondicionAccion clause : clauses) {
                    if (spfMappingHelper.isItemClause(clause.getCondvariab())) {
                        found = true;
                        conditionClauses.add(clause);
                    } else if ("cant".equals(clause.getCondvariab())) {
                        conditionClauses.add(clause);
                    }
                }
                if (found) {
                    // SPFRegla spfRegla = new SPFRegla("ParaTodoItem", "C");
                    // spfRegla.setCondiciones(conditionClauses);
                    // spfPromocion.getReglas().add(spfRegla);

                    // validar que no existe ya la condicion
                    boolean addCondition = true;
                    List<SPFCondicionAccion> currentConditionClauses = getItemConditionClauses("ParaTodoItem",
                            spfPromocion);
                    if (!CollectionUtils.isEmpty(currentConditionClauses)) {
                        if (existInCondition(currentConditionClauses, conditionClauses))
                            addCondition = false;
                    } else {
                        currentConditionClauses = getItemConditionClauses("SiExisteItem", spfPromocion);
                        if (!CollectionUtils.isEmpty(currentConditionClauses)) {
                            if (existInCondition(currentConditionClauses, conditionClauses))
                                addCondition = false;
                        }
                    }

                    if (addCondition) {
                        String accCode = ITEM_EXISTS_HEADER;
                        for (SPFCondicionAccion clause : conditionClauses) {
                            if (spfMappingHelper.isHierarchyClause(clause.getCondvariab())) {
                                accCode = FOR_EVERY_ITEM_HEADER;
                                break;
                            }
                        }
                        SPFRegla spfRegla = new SPFRegla(accCode, "C");
                        spfRegla.setCondiciones(conditionClauses);
                        spfPromocion.getReglas().add(spfRegla);
                    }
                }
            }

        }
    }

    public static List<List<String>> splitByStringLength(List<String> list) {
        Map<Integer, List<String>> result = new HashMap<>();
        for (String string : list) {
            int length = string.length();
            if (result.containsKey(length)) {
                result.get(length).add(string);
            } else {
                List<String> newList = new ArrayList<>();
                newList.add(string);
                result.put(length, newList);
            }
        }
        return new ArrayList<>(result.values());
    }

    @SneakyThrows
    private List<SPFCondicionAccion> getClauses(SingleRule jarvisRule, String seller, boolean isExclusion, int parenthesisLogicCode) {
        List<SPFCondicionAccion> spfCondiciones = new ArrayList<SPFCondicionAccion>();
        String operator = getSPFOperator(jarvisRule, isExclusion, seller);

        if (jarvisAttributeHelper.isCategoryAttribute(jarvisRule.getKey(), seller) &&
                jarvisRule.getValue().getMultiValue() != null &&
                jarvisRule.getValue().getMultiValue().size() > 0) {
            List<List<String>> differentCategoryGroups = splitByStringLength(jarvisRule.getValue().getMultiValue());
            for (List<String> values : differentCategoryGroups) {
                jarvisRule.getValue().setMultiValue(values);
                String attributeCode = getSpfAttributeCode(jarvisRule, seller);
                SPFCondicionAccion spfCondicion = getClause(attributeCode, operator, jarvisRule.getValue(), seller);
                if (parenthesisLogicCode != 0)
                    spfCondicion.setCondlogic(PANGUI_OR);
                if (parenthesisLogicCode == 1)
                    spfCondicion.setCondpareini("1");
                if (parenthesisLogicCode == 2)
                    spfCondicion.setCondparefin("1");
                spfCondiciones.add(spfCondicion);
            }
        } else {
            String attributeCode = getSpfAttributeCode(jarvisRule, seller);
            SPFCondicionAccion spfCondicion = getClause(attributeCode, operator, jarvisRule.getValue(), seller);
            if (parenthesisLogicCode != 0)
                spfCondicion.setCondlogic(PANGUI_OR);
            if (parenthesisLogicCode == 1)
                spfCondicion.setCondpareini("1");
            if (parenthesisLogicCode == 2)
                spfCondicion.setCondparefin("1");
            spfCondiciones.add(spfCondicion);
        }

        return spfCondiciones;
    }

    private SPFCondicionAccion getClause(String spfAttributeCode, String operator,
                                         com.falabella.spf.model.jarvis.Value jarvisValue, String seller) {
        SPFCondicionAccion spfCondicion = new SPFCondicionAccion();
        spfCondicion.setCondtipvar(null);
        spfCondicion.setCondvaldesc(null);
        spfCondicion.setCondoper(operator);
        spfCondicion.setCondvariab(spfAttributeCode);
        try {
            spfCondicion.setCondtipval(spfMappingHelper.getAttributeDataType(spfAttributeCode, seller));
        } catch (Exception ex) {
            logger.error("on getClause(...)" + ex.getMessage());
        }

        if (jarvisValue.getMultiValue() != null && jarvisValue.getMultiValue().size() > 0) {
            SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
            spfCondicion.setLista(spfListaAsociada);
            // spfListaAsociada.setCodigos(jarvisValue.getMultiValue());
            String str = "";
            String desc = "";

            
            
            
            
            if ("sku".equals(spfAttributeCode)) {
                if (FACL.equalsIgnoreCase(seller)) {
                    logger.info("[SKU-TRACE] FACL multivalue bypass mapper, using raw values: {}", jarvisValue.getMultiValue());
                } else {
                    final ExecutorService executorService = Executors.newFixedThreadPool(MAX_PARALELL_API_CALLS);
                    List<CompletableFuture<String>> futures = jarvisValue.getMultiValue().stream()
                        .map(strValue -> CompletableFuture.supplyAsync(() ->
                            mappingRestClient.getSellerSkus(seller.toUpperCase(), strValue, 0), executorService))
                        .collect(Collectors.toList());

                    List<String> sellerSkus = futures.stream()
                        .map(CompletableFuture::join)
                        .collect(Collectors.toList());

                    jarvisValue.setMultiValue(sellerSkus);
                }
            }

            if ("cliente".equals(spfAttributeCode)) {
                if (customerSegmentRestClient != null) {
                    List<String> resolvedRuts = new ArrayList<>();
                    for (String segmentIdOrRut : jarvisValue.getMultiValue()) {
                        List<String> ruts = customerSegmentRestClient.getRutsBySegmentId(segmentIdOrRut, seller, "");
                        if (ruts != null && !ruts.isEmpty()) {
                            resolvedRuts.addAll(ruts);
                        } else {
                            resolvedRuts.add(segmentIdOrRut);
                        }
                    }
                    jarvisValue.setMultiValue(resolvedRuts.stream().distinct().collect(Collectors.toList()));
                }
            }

            if ("marca".equals(spfAttributeCode)) {
                final ExecutorService executorService = Executors.newFixedThreadPool(MAX_PARALELL_API_CALLS);
                List<CompletableFuture<List<String>>> futures = jarvisValue.getMultiValue().stream()
                        .map(strValue -> CompletableFuture.supplyAsync(() ->
                                mappingRestClient.getSellerBrandIds(seller.toUpperCase(), strValue), executorService))
                        .collect(Collectors.toList());

                List<String> sellerBrands = futures.stream()
                        .map(CompletableFuture::join)
                        .flatMap(List::stream)
                        .distinct()
                        .collect(Collectors.toList());

                if (sellerBrands != null && !sellerBrands.isEmpty()) {
                    if (FAPE.equalsIgnoreCase(seller)) {
                        List<String> mappedBrands = new ArrayList<>();
                        for (String strValue : sellerBrands) {

                            BrandLookupResult result = fapeBrandLookupService.checkBrand(strValue);
                            String cmarca = result.getBrandCode();
                            logger.info("[BRAND-TRACE] FAPE mapeo xdesc='{}' cmarca='{}' fromCache={}",
                                    strValue, cmarca, result.isFromCache());
                            mappedBrands.add(cmarca);
                        }

                        sellerBrands = mappedBrands.stream().distinct().collect(Collectors.toList());
                    }

                }

                jarvisValue.setMultiValue(sellerBrands);
            }

            for (String strValue : jarvisValue.getMultiValue()) {
                if ((TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller) || FACO.equalsIgnoreCase(seller)) && CategoryMappingHelper.isCategoryAttribute(spfAttributeCode)) {
                    if (!strValue.isBlank() && String.valueOf(strValue.charAt(0)).equalsIgnoreCase("T")) {
                        strValue = "J" + strValue.substring(1);
                    }
                    if(FACL.equalsIgnoreCase(seller) || FACO.equalsIgnoreCase(seller))  {
                        String childValue = spfMappingHelper.getChildValue(spfAttributeCode, strValue, seller);
                        if (childValue != null && !childValue.isEmpty()) {
                            strValue = childValue;
                        }
                    }


                }

                    spfListaAsociada.getCodigos().add(strValue);
                if ("sku".equals(spfAttributeCode) && "facl".equalsIgnoreCase(seller)) {
                    logger.info("[SKU-TRACE] multivalue getDescription: attribute={} value='{}' seller={}", spfAttributeCode, strValue, seller);
                }
                String description = null;
                try {
                    // cliente no tiene validacion SQL: la descripcion es el mismo valor
                    description = "cliente".equals(spfAttributeCode)
                            ? strValue
                            : spfMappingHelper.getDescription(spfAttributeCode, strValue, seller);
                    spfListaAsociada.getDescripcion().add(description);
                } catch (Exception ex) {
                    logger.error("on getClause(...)" + ex.getMessage());
                }
                if (StringUtils.hasLength(description) && (desc.length() + description.length()) + 1 < 100) {
                    if (desc.length() > 0)
                        desc += ",";
                    desc += description;
                }
                if ((str.length() + strValue.length()) + 1 < 100) {
                    if (str.length() > 0)
                        str += ",";
                    str += strValue;
                }
            }
            spfCondicion.setCondvalor(str);
            spfCondicion.setCondvaldesc(desc);
        } else {
            try {
                String value = jarvisValue.getSingleValue();

                if ("sku".equals(spfAttributeCode)) {
                    String platformSku = value;
                    if (FACL.equalsIgnoreCase(seller)) {
                        logger.info("[SKU-TRACE] FACL single bypass mapper, using raw value={}", platformSku);
                    } else {
                        value = mappingRestClient.getSellerSkus(seller.toUpperCase(), value, 0);
                        logger.info("[SKU-TRACE] seller={} platformSku={} sellerSku={} len={}", seller, platformSku, value, value != null ? value.length() : -1);
                    }
                } else if ("marca".equals(spfAttributeCode)) {
                    List<String> brandIds = mappingRestClient.getSellerBrandIds(seller.toUpperCase(), value);

                    if (FAPE.equalsIgnoreCase(seller)) {
                        List<String> mappedBrands = new ArrayList<>();
                        if (brandIds != null && !brandIds.isEmpty()) {
                            for (String strValue : brandIds) {

                                BrandLookupResult result = fapeBrandLookupService.checkBrand(strValue);
                                String cmarca = result.getBrandCode();
                                logger.info("[BRAND-TRACE] FAPE mapeo xdesc='{}' cmarca='{}' fromCache={}",
                                        strValue, cmarca, result.isFromCache());
                                mappedBrands.add(cmarca);
                            }
                            brandIds = mappedBrands.stream().distinct().collect(Collectors.toList());
                        }

                    }

                    if (brandIds.size() > 1) {
                        String listOper = "<>".equals(operator) ? "notin" : "in";
                        spfCondicion.setCondoper(listOper);
                        SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
                        spfCondicion.setLista(spfListaAsociada);
                        String str = "";
                        String desc = "";
                        for (String brandId : brandIds) {
                            spfListaAsociada.getCodigos().add(brandId);
                            String brandDesc = null;
                            try {
                                brandDesc = spfMappingHelper.getDescription(spfAttributeCode, brandId, seller);
                                spfListaAsociada.getDescripcion().add(brandDesc);
                            } catch (Exception ex) {
                                logger.error("on getClause(...)" + ex.getMessage());
                            }
                            if (StringUtils.hasLength(brandDesc) && (desc.length() + brandDesc.length()) + 1 < 100) {
                                if (desc.length() > 0) desc += ",";
                                desc += brandDesc;
                            }
                            if ((str.length() + brandId.length()) + 1 < 100) {
                                if (str.length() > 0) str += ",";
                                str += brandId;
                            }
                        }
                        spfCondicion.setCondvalor(str);
                        spfCondicion.setCondvaldesc(desc);
                        return spfCondicion;
                    }
                    value = brandIds.get(0);
                } else if ("cliente".equals(spfAttributeCode)) {
                    if (customerSegmentRestClient != null) {
                        List<String> ruts = customerSegmentRestClient.getRutsBySegmentId(value, seller, "");
                        if (ruts != null && !ruts.isEmpty()) {
                            String listOper = "<>".equals(operator) ? "notin" : "in";
                            spfCondicion.setCondoper(listOper);
                            SPFListaAsociada spfListaAsociada = new SPFListaAsociada();
                            spfCondicion.setLista(spfListaAsociada);
                            String str = "";
                            String desc = "";
                            for (String rut : ruts) {
                                spfListaAsociada.getCodigos().add(rut);
                                spfListaAsociada.getDescripcion().add(rut);
                                if (StringUtils.hasLength(rut) && (desc.length() + rut.length()) + 1 < 100) {
                                    if (desc.length() > 0) desc += ",";
                                    desc += rut;
                                }
                                if ((str.length() + rut.length()) + 1 < 100) {
                                    if (str.length() > 0) str += ",";
                                    str += rut;
                                }
                            }
                            spfCondicion.setCondvalor(str);
                            spfCondicion.setCondvaldesc(desc);
                            return spfCondicion;
                        }
                    }
                }

                if ((TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller)) && CategoryMappingHelper.isCategoryAttribute(spfAttributeCode)) {

                    if (!value.isBlank() && String.valueOf(value.charAt(0)).equalsIgnoreCase("T")) {
                        value = "J" + value.substring(1);
                    }
                    if (FACL.equalsIgnoreCase(seller)) { value = spfMappingHelper.getChildValue(spfAttributeCode, value, seller);
                    }

                }else  if ((FACO.equalsIgnoreCase(seller)) && CategoryMappingHelper.isCategoryAttribute(spfAttributeCode)) {
                    if (!value.isBlank() && String.valueOf(value.charAt(0)).equalsIgnoreCase("T")) {
                        value = "J" + value.substring(1);
                    }
                     value = spfMappingHelper.getChildValue(spfAttributeCode, value, seller);

                }

                    spfCondicion.setCondvalor(value);

                if ("sku".equals(spfAttributeCode) && "facl".equalsIgnoreCase(seller)) {
                    logger.info("[SKU-TRACE] getDescription1 called: attribute={} value='{}' rpad_equivalent='{}' seller={}", spfAttributeCode, value, String.format("%-15s", value), seller);
                }

                String description = spfMappingHelper.getDescription(spfAttributeCode, value, seller);
                spfCondicion.setCondvaldesc(description);
            } catch (Exception ex) {
                logger.error("on getClause(...)" + ex.getMessage());
            }
        }
        return spfCondicion;
    }

    // private String getConditionCode(SingleRule jarvisRule, SpfToJarvisMap
    // spfToJarvisMap) {
    private String getConditionCode(SingleRule jarvisRule, String seller, String spfConditionCode) {
        /*
         * String spfAttribute =
         * spfToJarvisMap.getAttributeByJarvisId(jarvisRule.getKey());
         * if (spfAttribute != null) {
         * if ("sku".equals(spfAttribute))
         * return "SiExisteItem";
         * if ("tcliente".equals(spfAttribute) &&
         * !"TOPE".equals(PaymentMappingHelper.BUCOUNTRY))
         * return "SiClienteCumpleQue";
         * if ("marca".equals(spfAttribute))
         * return "ParaTodoItem";
         * if ("marca".equals(spfAttribute))
         * return "ParaTodoItem";
         * if ("estilo".equals(spfAttribute))
         * return "ParaTodoItem";
         * if ("tprod".equals(spfAttribute))
         * return "ParaTodoItem";
         * if ("temporada".equals(spfAttribute))
         * return "ParaTodoItem";
         * }
         */
        ArrayList<String> values = new ArrayList<String>();
        String value = jarvisRule.getValue().getSingleValue();
        if (value == null) {
            values = (ArrayList<String>) jarvisRule.getValue().getMultiValue();
        } else {
            values.add(value);
        }
        JarvisToSpfMapping jarvisToSpfMapping = jarvisToSpfMappingHelper
                .getMappingByJarvisAttributeId(jarvisRule.getKey(), seller);
        if (jarvisToSpfMapping != null) {
            if ((TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller))
                    && CUSTOMER_COMPLIES_HEADER.equals(jarvisToSpfMapping.getSpfConditionCode())) {
                if (TOPE_EMPLOYEE_CLIENT_TYPES.containsAll(values)) {
                    jarvisToSpfMapping.setSpfConditionCode(COMPLIES_HEADER);
                } else {
                    Boolean hasSomeEmployeeIds = false;
                    for (String clientValue : values) {
                        if (TOPE_EMPLOYEE_CLIENT_TYPES.contains(clientValue)) {
                            hasSomeEmployeeIds = true;
                        }
                    }
                    if (hasSomeEmployeeIds) return null;
                    jarvisToSpfMapping.setSpfConditionCode(CUSTOMER_GROUP_COMPLIES_HEADER);
                }
            }
            // if ("TOPE".equalsIgnoreCase(seller) &&
            // "SiPagoCumpleQue".equals(jarvisToSpfMapping.getSpfConditionCode()))
            if ("SiPagoCumpleQue".equals(jarvisToSpfMapping.getSpfConditionCode()))
                return spfConditionCode == null || spfConditionCode.length() == 0 ? null : spfConditionCode;
            if ((jarvisRule.getOperator().equalsIgnoreCase(">=") ||
                    jarvisRule.getOperator().equalsIgnoreCase("<=")) &&
                    (jarvisToSpfMapping.getSpfAttributeCode().equalsIgnoreCase("cant") ||
                            jarvisToSpfMapping.getSpfAttributeCode().equalsIgnoreCase("monto"))
            ) {
                // Para FAPE: cuando es >= y monto, tratarlo como MontoMinimo
                if (FAPE.equalsIgnoreCase(seller) && 
                    jarvisRule.getOperator().equalsIgnoreCase(">=") &&
                    jarvisToSpfMapping.getSpfAttributeCode().equalsIgnoreCase("monto")) {
                    return MINIMUM_AMOUNT_HEADER;
                }
                return RANGE_AMOUNT_QUANTITY_HEADER;
            }
            if (jarvisRule.getOperator().equalsIgnoreCase("every") &&
                    (jarvisToSpfMapping.getSpfAttributeCode().equalsIgnoreCase("cant") ||
                            jarvisToSpfMapping.getSpfAttributeCode().equalsIgnoreCase("monto"))
            ) {
                return POR_CADA_HEADER;
            }
            if (jarvisToSpfMapping.getSpfConditionCode() == null && spfConditionCode != null && !spfConditionCode.isEmpty()) {
                return spfConditionCode;
            }
            if (spfConditionCode != null &&
                    !spfConditionCode.isEmpty()
                    && PRODUCT_CONDITION_CODES.contains(jarvisToSpfMapping.getSpfConditionCode())
                    && FOR_EVERY_ITEM_HEADER.equalsIgnoreCase(spfConditionCode)) {
                return spfConditionCode;
            }
            
            // Para FAPE: cambiar "SiExisteItem" a "ParaTodoItem"
            if (FAPE.equalsIgnoreCase(seller) && 
                ITEM_EXISTS_HEADER.equals(jarvisToSpfMapping.getSpfConditionCode())) {
                return FOR_EVERY_ITEM_HEADER;
            }
            
            return jarvisToSpfMapping.getSpfConditionCode();
        }
        return null;
    }

    // private String getBenefitCode(SingleRule jarvisRule, SpfToJarvisMap
    // spfToJarvisMap, boolean hasItemsInAction) {
    // // si es "Item discount" y no tiene productos en las acciones, entonces es
    // descuento a condiciones.
    // if (isItemDiscount(jarvisRule, spfToJarvisMap)) {
    // if (!hasItemsInAction)
    // return "DescuentoACondicion";
    // else
    // return "DescuentoItems";
    // }
    // return null;
    // }

    // private String getSpfAttributeCode(SingleRule jarvisRule, SpfToJarvisMap
    // spfToJarvisMap) {
    // String spfAttribute =
    // spfToJarvisMap.getAttributeByJarvisId(jarvisRule.getKey());
    // return spfAttribute;
    // }

    private String getSpfAttributeCode(SingleRule jarvisRule, String seller) {
        if (jarvisAttributeHelper.isCategoryAttribute(jarvisRule.getKey(), seller)) {
            if (jarvisRule.getValue().getSingleValue() != null) {
                return CategoryMappingHelper.getSpfCategoryCodeFromJarvisValue(jarvisRule.getValue().getSingleValue(),
                        seller);
            } else if (jarvisRule.getValue().getMultiValue() != null) {
                return CategoryMappingHelper
                        .getSpfCategoryCodeFromJarvisValue(jarvisRule.getValue().getMultiValue().get(0), seller);
            }
        } else {
            JarvisToSpfMapping jarvisToSpfMapping = jarvisToSpfMappingHelper
                    .getMappingByJarvisAttributeId(jarvisRule.getKey(), seller);
            if (jarvisToSpfMapping != null && jarvisToSpfMapping.getSpfAttributeCode() != null) {
                // Validación por seller: catalog.product.id solo para FACO
                String spfAttributeCode = jarvisToSpfMapping.getSpfAttributeCode();
                if ("estilo".equals(spfAttributeCode) && !"faco".equalsIgnoreCase(seller)) {
                    // Product ID mapping solo aplica para FACO, ignorar para otros sellers
                    return null;
                }
                return spfAttributeCode;
            } else if (jarvisToSpfMapping != null && jarvisToSpfMapping.getValueMapping() != null) {
                for (ValueMapping valueMapping : jarvisToSpfMapping.getValueMapping()) {
                    if (valueMapping.getValue().equals(jarvisRule.getValue().getSingleValue()))
                        return valueMapping.getSpfAttributeCode();
                }
            }
        }
        return null;
    }

    private String getProration(String proration, String seller) {
        String PANGUI_PRORATION = PANGUI_PRORATE_OVER_CONDITION_ITEMS;
        
        // Para FAPE, si no hay proration específico, usar PANGUI_AUTOMATIC_PRORATE por defecto
        if (proration == null && FAPE.equalsIgnoreCase(seller)) {
            return PANGUI_AUTOMATIC_PRORATE;
        }
        
        switch (proration) {
            case NO_PRORATE:
                PANGUI_PRORATION = NO_PRORATE;
                break;
            case PRORATE_OVER_CONDITION_ITEMS:
               PANGUI_PRORATION = PANGUI_PRORATE_OVER_CONDITION_ITEMS;
                break;
            case PRORATE_OVER_ACTION_ITEMS:
               PANGUI_PRORATION = PANGUI_PRORATE_OVER_ACTION_ITEMS;
                break;
            case PRORATE_OVER_CONDITION_AND_ACTION_ITEMS:
               PANGUI_PRORATION = PANGUI_PRORATE_OVER_CONDITION_AND_ACTION_ITEMS;
                break;
            case PRORATE_OVEER_ALL_ITEMS_IN_CART:
               PANGUI_PRORATION = PANGUI_PRORATE_OVEER_ALL_ITEMS_IN_CART;
                break;
            case PRORATE_OVER_PROMOTED_ITEMS:
               // Para FAPE: mapear a "todos los items", para otros sellers: usar comportamiento default
               if ("FAPE".equalsIgnoreCase(seller)) {
                   PANGUI_PRORATION = PANGUI_AUTOMATIC_PRORATE;
               } else  if ("FACO".equalsIgnoreCase(seller)) {
                   PANGUI_PRORATION = PANGUI_AUTOMATIC_PRORATE;
               } else {
                   PANGUI_PRORATION = PANGUI_AUTOMATIC_PRORATE;
               }
                break;
            default:
                // Para FAPE, cuando no se reconoce el tipo, usar PANGUI_AUTOMATIC_PRORATE
                if ("FAPE".equalsIgnoreCase(seller)) {
                    PANGUI_PRORATION = PANGUI_AUTOMATIC_PRORATE;
                } else {
                    PANGUI_PRORATION = PANGUI_PRORATE_OVER_CONDITION_ITEMS;
                }
        }
        
        return PANGUI_PRORATION;
    }

    private String getStackabilityType(Stackability stackability) {
        if (stackability == null)
            return "O";
        if ("Non Stackable".equals(stackability.getType()) && stackability.isBestDiscount())
            return "O";
        if ("Non Stackable".equals(stackability.getType()) && !stackability.isBestDiscount())
            return "N";
        if ("Final Discount".equals(stackability.getType()))
            return "A";
        if ("Stackable".equals(stackability.getType()) && !stackability.isBestDiscount())
            return "S";
        if ("Final Discount".equals(stackability.getType()) && stackability.isBestDiscount())
            return "O";
        if ("Final Discount".equals(stackability.getType()) && !stackability.isBestDiscount())
            return "A";
        return "O";
    }

    private boolean isMultivalue(SingleRule jarvisRule) {
        return "anyOf".equals(jarvisRule.getOperator()) || "noneOf".equals(jarvisRule.getOperator());
    }

    private String getSPFOperator(SingleRule jarvisRule, boolean isExclusion, String seller) {
        if ("anyOf".equals(jarvisRule.getOperator())) {
            if (isExclusion)
                return "notin";
            return "in";
        }
        if ("noneOf".equals(jarvisRule.getOperator()))
            return "notin";
        if ("isEqualTo".equals(jarvisRule.getOperator())) {
            if (isExclusion)
                return "<>";
            return "=";
        }
        if ("every".equals(jarvisRule.getOperator())) {
            return "=";
        }
        
        // Para FAPE: cambiar >= a =
        if (FAPE.equalsIgnoreCase(seller) && ">=".equals(jarvisRule.getOperator())) {
            return "=";
        }
        
        return jarvisRule.getOperator();
    }

    // private boolean isItemDiscount(SingleRule jarvisRule, SpfToJarvisMap
    // spfToJarvisMap) {
    // String spfAttribute =
    // spfToJarvisMap.getActionByJarvisId(jarvisRule.getKey());
    // return "Item discount".equals(spfAttribute);
    // }

    private String getDiscountValue(Ruleset ruleset, String seller) {
        if (ruleset == null || ruleset.getRules() == null || ruleset.getRules().isEmpty()) {
            return null;
        }

        for (Rule jarvisRule : ruleset.getRules()) {
            if (jarvisRule instanceof SingleRule) {
                String key = ((SingleRule) jarvisRule).getKey();
                String singleValue = ((SingleRule) jarvisRule).getValue() != null ?
                        ((SingleRule) jarvisRule).getValue().getSingleValue() : "null";

                if (jarvisAttributeHelper.isDiscountValue(key, seller) || jarvisAttributeHelper.isDiscountListId(key, seller)) {
                    return singleValue;
                }
            }
        }

        return null;
    }

    private String getAttributeValueFromRulesAsSingleValue(String attributeFullName, List<Rule> rules, String seller) {
        if (rules != null) {
            for (Rule jarvisRule : rules) {
                if (jarvisRule instanceof SingleRule) {
                    String key = ((SingleRule) jarvisRule).getKey();
                    JarvisAttribute jarvisAttribute = jarvisAttributeHelper.getAttributeById(key, seller);
                    if (jarvisAttribute != null) {
                        String tmp = jarvisAttribute.getEntityDomain() + "." + jarvisAttribute.getEntityName() + "."
                                + jarvisAttribute.getName();
                        if (tmp.equals(attributeFullName))
                            return ((SingleRule) jarvisRule).getValue().getSingleValue();
                    }
                } else {
                    String value = getAttributeValueFromRulesAsSingleValue(attributeFullName,
                            getAsRuleList((MultiRule) jarvisRule), seller);
                    if (value != null)
                        return value;
                }
            }
        }
        return null;
    }

    private List<String> getAttributeValueFromRulesAsMultiValue(String attributeFullName, List<Rule> rules,
                                                                String seller) {
        if (rules != null) {
            for (Rule jarvisRule : rules) {
                if (jarvisRule instanceof SingleRule) {
                    String key = ((SingleRule) jarvisRule).getKey();
                    JarvisAttribute jarvisAttribute = jarvisAttributeHelper.getAttributeById(key, seller);
                    if (jarvisAttribute != null) {
                        String tmp = jarvisAttribute.getEntityDomain() + "." + jarvisAttribute.getEntityName() + "."
                                + jarvisAttribute.getName();
                        if (tmp.equals(attributeFullName)) {
                            if (((SingleRule) jarvisRule).getValue().getSingleValue() != null)
                                return Arrays.asList(((SingleRule) jarvisRule).getValue().getSingleValue());
                            else if (((SingleRule) jarvisRule).getValue().getMultiValue() != null)
                                return ((SingleRule) jarvisRule).getValue().getMultiValue();
                        }
                    }
                } else {
                    List<String> list = getAttributeValueFromRulesAsMultiValue(attributeFullName,
                            getAsRuleList((MultiRule) jarvisRule), seller);
                    if (list != null)
                        return list;
                }
            }
        }
        return null;
    }

    private static final Set<String> OFFER_TYPE_VALUES = Set.of(
            "Item discount",
            "Cart discount",
            "Shipping discount",
            "BXGY discount",
            "Group discount",
            "Installment discount",
            "Add Coupon To cart",
            "Discount list",
            "Tax discount"
    );

    private String getValueForKeyInRules(List<Rule> rules, JarvisAttribute attribute) {
        if (rules == null || attribute == null)
            return null;
        for (Rule jarvisRule : rules) {
            if (jarvisRule instanceof SingleRule) {
                String key = ((SingleRule) jarvisRule).getKey();
                if (attribute.getId().equals(key)) {
                    return ((SingleRule) jarvisRule).getValue().getSingleValue();
                }
            } else if (jarvisRule instanceof MultiRule) {
                String value = getValueForKeyInRules(getAsRuleList((MultiRule) jarvisRule), attribute);
                if (StringUtils.hasLength(value))
                    return value;
            }
        }
        if ("offerType".equalsIgnoreCase(attribute.getName())) {
            return findOfferTypeValueInRules(rules);
        }
        return null;
    }

    private String findOfferTypeValueInRules(List<Rule> rules) {
        if (rules == null)
            return null;
        for (Rule jarvisRule : rules) {
            if (jarvisRule instanceof SingleRule) {
                String value = ((SingleRule) jarvisRule).getValue().getSingleValue();
                if (StringUtils.hasLength(value) && OFFER_TYPE_VALUES.contains(value))
                    return value;
            } else if (jarvisRule instanceof MultiRule) {
                String value = findOfferTypeValueInRules(getAsRuleList((MultiRule) jarvisRule));
                if (StringUtils.hasLength(value))
                    return value;
            }
        }
        return null;
    }

    private String getSpfDiscountType(Ruleset ruleset, String seller, Boolean isFinalDiscount) throws Exception {

        JarvisAttribute attributeOfferType = jarvisAttributeHelper.getAttributeByName("offerType", seller);
        if (attributeOfferType == null) {
            logger.warn("Missing Jarvis attribute 'offerType' for seller [{}] when resolving discount type", seller);
            throw new Exception("Missing Jarvis attribute 'offerType' for seller [" + seller + "]");
        }
        String offerType = getValueForKeyInRules(ruleset.getRules(), attributeOfferType);
        if (!StringUtils.hasLength(offerType)) {
            logger.warn("Missing or empty offerType in offers rules for seller [{}] when resolving discount type. Rules: {}", seller,
                    ruleset.getRules());
            throw new Exception("Missing or empty offerType for seller [" + seller + "]");
        }

        if(offerType.equalsIgnoreCase(DISCOUNT_LIST_OFFER_VALUE))
            return DISCOUNT_LIST;

        for (Rule jarvisRule : ruleset.getRules()) {
            if (jarvisRule instanceof SingleRule) {
                String key = ((SingleRule) jarvisRule).getKey();
                if (jarvisAttributeHelper.isDiscountType(key, seller)) {
                    String discountType = ((SingleRule) jarvisRule).getValue().getSingleValue();
                    if (AMOUNT_OF_DISCOUNT_VALUE.equals(discountType))
                        return offerType.equalsIgnoreCase(GROUP_DISCOUNT_OFFER_VALUE) ? GROUP_DISCOUNT : SIMPLE_DISCOUNT;
                    if (PERCENTAGE_OFF_DISCOUNT_VALUE.equals(discountType))
                        return isFinalDiscount ? ADDITIONAL_PERCENTAGE_OFF : PERCENTAGE_OFF;
                    if (FIXED_PRICE_DISCOUNT_VALUE.equals(discountType))
                        return FIXED_PRICE;
                    throw new Exception("NotImplementedException");
                }
            }
        }
        throw new Exception("NotImplementedException");
    }

    private String getSpfActionCode(Promotion jarvisPromotion, String seller, boolean isFakeBXGY) throws Exception {

        if (jarvisPromotion.isCombinationPromotion())
            return COMBO_CONDITIONS_HEADER;
        if (isFakeBXGY)
            return CONDITION_DISCOUNT_HEADER;

        JarvisAttribute attributeOfferType = jarvisAttributeHelper.getAttributeByName("offerType", seller);
        if (attributeOfferType == null) {
            logger.warn("Missing Jarvis attribute 'offerType' for seller [{}] when resolving action code", seller);
            throw new Exception("Missing Jarvis attribute 'offerType' for seller [" + seller + "]");
        }
        String offerType = getValueForKeyInRules(jarvisPromotion.getActions().getOffers().getRules(), attributeOfferType);
        if (!StringUtils.hasLength(offerType)) {
            logger.warn("Missing or empty offerType in actions.offers.rules for seller [{}]. Rules: {}", seller,
                    jarvisPromotion.getActions().getOffers().getRules());
            throw new Exception("Missing or empty offerType for seller [" + seller + "]");
        }

        if (offerType.equals(ITEM_DISCOUNT_OFFER_VALUE)) {
            if (hasItemsInAction(jarvisPromotion.getActions().getRuleset(), seller))
                return ITEM_DISCOUNT_HEADER;
            else
                return CONDITION_DISCOUNT_HEADER;
        }

        if (offerType.equals(BXGY_DISCOUNT_OFFER_VALUE)) {
            Boolean isFinalDiscount = "Final Discount".equals(jarvisPromotion.getStackability().getType());
            String discountValue = getDiscountValue(jarvisPromotion.getActions().getOffers(), seller);
            String discountType = getSpfDiscountType(jarvisPromotion.getActions().getOffers(), seller, isFinalDiscount);
            // si es % de descuento con valor 100 --> item más barato gratis.
            if (isPercentOff(discountType) && discountValue.equals("100"))
                return CHEAPER_ITEM_HEADER;
                // si es precio fijo con valo 0 --> item más barato gratis.
            else if (isFixedPrice(discountType) && discountValue.equals("0"))
                return CHEAPER_ITEM_HEADER;
                // cualquier otro caso es item más barato con descuento.
            else
                return CHEAPER_ITEM_WITH_DESC_HEADER;
        }

        if (offerType.equals(GROUP_DISCOUNT_OFFER_VALUE)) {
            Boolean isCombo = jarvisPromotion.getCustomFlags().getValue().getMultiValue().stream().anyMatch(COMBO_PROMO_FLAG::equalsIgnoreCase);
            if (isCombo) {
                return COMBO_CONDITIONS_HEADER;
            }
            return TOTAL_DISCOUNT_CONDITION_HEADER;
        }

        if (offerType.equals(DISCOUNT_LIST_OFFER_VALUE)) {
             return DISCOUNT_LIST_HEADER;
        }

        // Unsupported offer types: Cart discount, Shipping discount, Installment discount,
        // Add Coupon To cart, Tax discount — not yet mapped to a SPF action code.
        logger.warn("Unsupported offerType [{}] for seller [{}] — promotion will be skipped", offerType, seller);
        throw new Exception("Unsupported offerType [" + offerType + "] for seller [" + seller + "]");
    }

    private boolean hasItemsInAction(Ruleset ruleset, String seller) {
        if (ruleset == null || ruleset.getRules() == null || ruleset.getRules().size() == 0)
            return false;

        return hasItemsInAction(ruleset.getRules(), seller);
    }

    private boolean hasItemsInAction(List<Rule> rules, String seller) {
        for (Rule jarvisRule : rules) {
            if (jarvisRule instanceof SingleRule) {
                return jarvisAttributeHelper.isItemAttribute(((SingleRule) jarvisRule).getKey(), seller);
            } else
                return hasItemsInAction(Arrays.asList(jarvisRule), seller);
        }
        return false;
    }

    private boolean isPercentOff(String discountType) {
        if (discountType == null)
            return false;
        return "Percentage off".equals(discountType) || "pdesc".equals(discountType);
    }

    private boolean isFixedPrice(String discountType) {
        if (discountType == null)
            return false;
        return "Fixed price".equals(discountType) || "pfijo".equals(discountType);
    }

    private boolean isBXGY(List<Rule> rules, String seller) {
        JarvisAttribute attributeOfferType = jarvisAttributeHelper.getAttributeByName("offerType", seller);
        if (attributeOfferType == null)
            return false;
        String offerType = getValueForKeyInRules(rules, attributeOfferType);
        return "BXGY discount".equalsIgnoreCase(offerType);
    }
    
    /*
     * Usado para determinar si el el BXGY es "fake". Es fake cuando los productos
     * definidos en las acciones de jarvis son4
     * distintos a los productos definidos en las condiciones de jarvis. En SPF
     * significa que el beneficio será un "descuento a condiciones".
     * Mientras que el BXGY "normal" corresponde a un "item más barato gratis" o
     * "item más barato con descuento"
     * en SPF.
     */
    private boolean isFakeBXGY(Promotion jarvisPromotion, String seller) {
        try {
            JarvisAttribute jarvisAttribute = jarvisAttributeHelper.getAttributeByFullName("promotion.offer.offerType",
                    seller);
            List<Rule> offersRules = jarvisPromotion.getActions().getOffers().getRules();
            String offerType = getValueForKeyInRules(offersRules, jarvisAttribute);
            if (!"BXGY discount".equalsIgnoreCase(offerType))
                return false;

            List<Rule> actionRules = jarvisPromotion.getActions().getRuleset().getRules();
            jarvisAttribute = jarvisAttributeHelper.getAttributeByFullName("catalog.variant.id", seller);
            Rule actionItemRule = findAttributeInRules(actionRules, jarvisAttribute);
            if (actionItemRule == null) {
                jarvisAttribute = jarvisAttributeHelper.getAttributeByFullName("catalog.category.id", seller);
                actionItemRule = findAttributeInRules(actionRules, jarvisAttribute);
            }
            if (actionItemRule == null) {
                jarvisAttribute = jarvisAttributeHelper.getAttributeByFullName("catalog.style.id", seller);
                actionItemRule = findAttributeInRules(actionRules, jarvisAttribute);
            }
            if (actionItemRule == null)
                return false;

            Rule conditionRule = findAttributeInRules(jarvisPromotion.getConditions().getRuleset().getRules(),
                    jarvisAttribute);
            if (conditionRule == null)
                return true;

            if (!conditionRule.getOperator().equals(actionItemRule.getOperator()))
                return true;

            if ("anyOf".equals(conditionRule.getOperator())) {
                List<String> conditionValue = ((SingleRule) conditionRule).getValue().getMultiValue();
                List<String> actionValue = ((SingleRule) actionItemRule).getValue().getMultiValue();
                return !actionValue.containsAll(conditionValue) || !conditionValue.containsAll(actionValue);
            } else {
                String conditionValue = ((SingleRule) conditionRule).getValue().getSingleValue();
                String actionValue = ((SingleRule) actionItemRule).getValue().getSingleValue();
                return !conditionValue.equals(actionValue);
            }
        } catch (Exception ex) {
            logger.error("on isFakeBXGY(...)" + ex.getMessage());
            return false;
        }
    }

    private List<Rule> getAsRuleList(MultiRule multiRule) {
        List<Rule> rules = new ArrayList<Rule>();
        for (SingleRule singleRule : multiRule.getRules()) {
            rules.add(singleRule);
        }
        return rules;
    }

    private boolean ignoreClauses(List<SPFCondicionAccion> spfClauses, String seller) throws Exception {
        if (spfClauses == null || spfClauses.size() == 0)
            return true;
        for (SPFCondicionAccion spfClause : spfClauses) {
            if (spfClause.getCondvariab() == null || spfClause.getCondvariab().length() == 0)
                return true;
            if ("tpago".equals(spfClause.getCondvariab()) && (TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller)))
                return true;
            if ("stpago".equals(spfClause.getCondvariab()) && (TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller)))
                return true;
            if ("tcliente".equals(spfClause.getCondvariab()) && (TOPE.equalsIgnoreCase(seller) || FACL.equalsIgnoreCase(seller))) {
                Boolean isEmployeeCodes = false;
                Boolean hasMixCodes = false;
                String values = spfClause.getCondvalor();
                if (values != null && !values.isEmpty() && spfClause.getLista() == null) {
                    isEmployeeCodes = TOPE_EMPLOYEE_CLIENT_TYPES.contains(values);
                } else if (spfClause.getLista() != null) {
                    Collection codes = spfClause.getLista().getCodigos();
                    for (Object code : codes) {
                        Boolean match = TOPE_EMPLOYEE_CLIENT_TYPES.contains(code);
                        if (!match) {
                            if (isEmployeeCodes) {
                                hasMixCodes = true;
                                break;
                            } else continue;
                        }
                        isEmployeeCodes = true;
                    }
                }
                if (hasMixCodes) {
                    String errorMessage = "Invalid segment codes, has mix of employee and other client types";
                    loggerService.logError(errorMessage);
                    return true;
                } else if (!isEmployeeCodes) {
                    logger.info("Its a grupo rule");
                    spfClause.setCondvariab("grupo");
                }
            }
        }
        return false;
    }

    private boolean hasPaymentType(Conditions jarvisConditions, String seller) {
        if (jarvisConditions == null || jarvisConditions.getRuleset() == null
                || jarvisConditions.getRuleset().getRules() == null
                || jarvisConditions.getRuleset().getRules().size() == 0)
            return false;
        return hasPaymentType(jarvisConditions.getRuleset().getRules(), seller);
    }

    private boolean hasPaymentType(List<Rule> rules, String seller) {
        JarvisAttribute attributePaymentIssuer = jarvisAttributeHelper.getAttributeByFullName("payment.issuer.value",
                seller);
        if (attributePaymentIssuer == null)
            return false;
        if (findAttributeInRules(rules, attributePaymentIssuer) != null)
            return true;

        JarvisAttribute attributePaymentOption = jarvisAttributeHelper.getAttributeByFullName("payment.option.value",
                seller);
        if (attributePaymentOption == null)
            return false;
        return findAttributeInRules(rules, attributePaymentOption) != null;
    }

    private Rule findAttributeInRules(List<Rule> rules, JarvisAttribute attribute) {
        for (Rule jarvisRule : rules) {
            if (jarvisRule instanceof SingleRule) {
                String key = ((SingleRule) jarvisRule).getKey();
                if (attribute.getId().equals(key)) {
                    return jarvisRule;
                }
            } else if (jarvisRule instanceof MultiRule) {
                Rule rule = findAttributeInRules(getAsRuleList((MultiRule) jarvisRule), attribute);
                if (rule != null)
                    return rule;
            }
        }
        return null;
    }

    private boolean hasAction(String actionCode, SPFPromocion spfPromocion) {
        return getRule(actionCode, spfPromocion, "B") != null;
    }

    private boolean hasCondition(String conditionCode, SPFPromocion spfPromocion) {
        return getRule(conditionCode, spfPromocion, "C") != null;
    }

    private List<SPFCondicionAccion> getItemConditionClauses(String ruleCode, SPFPromocion spfPromocion) {
        SPFRegla spfRegla = getRule(ruleCode, spfPromocion, "C");
        if (spfRegla != null) {
            List<SPFCondicionAccion> clauses = new ArrayList<SPFCondicionAccion>();
            for (SPFCondicionAccion clause : spfRegla.getCondiciones()) {
                if (spfMappingHelper.isItemClause(clause.getCondvariab()) || "cant".equals(clause.getCondvariab())) {
                    clauses.add(clause);
                }
            }
            return clauses;
        }
        return null;
    }

    private List<SPFCondicionAccion> getItemActionClauses(String ruleCode, SPFPromocion spfPromocion) {
        SPFRegla spfRegla = getRule(ruleCode, spfPromocion, "B");
        if (spfRegla != null) {
            List<SPFCondicionAccion> clauses = new ArrayList<SPFCondicionAccion>();
            for (SPFCondicionAccion clause : spfRegla.getCondiciones()) {
                if (spfMappingHelper.isItemClause(clause.getCondvariab()) || "cant".equals(clause.getCondvariab())) {
                    clauses.add(clause);
                }
            }
            return clauses;
        }
        return null;
    }

    private SPFRegla getRule(String ruleCode, SPFPromocion spfPromocion, String ruleType) {
        if (ruleCode == null || spfPromocion == null || ruleType == null)
            return null;
        for (SPFRegla spfRegla : spfPromocion.getReglas()) {
            if (ruleType.equals(spfRegla.getRegtipo()) && ruleCode.equals(spfRegla.getAcccode())) {
                return spfRegla;
            }
        }
        return null;
    }

    private boolean existInCondition(List<SPFCondicionAccion> currentConditionClauses,
                                     List<SPFCondicionAccion> conditionClauses) {
        try {
            for (SPFCondicionAccion spfClause : conditionClauses) {
                if (!"cant".equals(spfClause.getCondvariab())) {
                    boolean found = false;
                    for (SPFCondicionAccion spfCurrentClause : currentConditionClauses) {
                        if (spfClause.getCondvariab().equals(spfCurrentClause.getCondvariab())) {
                            if (spfClause.getCondoper().equals(spfCurrentClause.getCondoper())) {
                                if (("=".equals(spfClause.getCondoper()) || "<>".equals(spfClause.getCondoper()))
                                        && spfClause.getCondvalor().equals(spfCurrentClause.getCondvalor()))
                                    found = true;
                                else if (("in".equals(spfClause.getCondoper())
                                        || "notin".equals(spfClause.getCondoper())) &&
                                        spfCurrentClause.getLista().getCodigos()
                                                .containsAll(spfClause.getLista().getCodigos())) {
                                    found = true;
                                }
                            } else if ("=".equals(spfClause.getCondoper())
                                    && "in".equals(spfCurrentClause.getCondoper())) {
                                if (spfCurrentClause.getLista().getCodigos().contains(spfClause.getCondvalor()))
                                    found = true;
                            } else if ("<>".equals(spfClause.getCondoper())
                                    && "notin".equals(spfCurrentClause.getCondoper())) {
                                if (spfCurrentClause.getLista().getCodigos().contains(spfClause.getCondvalor()))
                                    found = true;
                            }
                            break;
                        }
                    }
                    if (!found)
                        return false;
                }
            }
            return true;
        } catch (

                Exception ex) {
            logger.error("on existInCondition(...)" + ex.getMessage());
            return false;
        }
    }

    private void mapRecurrence(Promotion jarvisPromotion, SPFPromocion spfPromocion) {
        if (jarvisPromotion == null || jarvisPromotion.getRecurrence() == null || spfPromocion == null)
            return;

        List<SPFHorario> spfHorarioList = new ArrayList<>();
        SimpleDateFormat sfd = new SimpleDateFormat("HH:mm:ss");
        for (Recurrence recurrence : jarvisPromotion.getRecurrence()) {
            try {
                SPFHorario spfHorario = new SPFHorario();
                spfHorario.setDhortipo("S");
                spfHorario.setDhordesde(sfd.parse(recurrence.getStartTime()));
                spfHorario.setDhorhasta(sfd.parse(recurrence.getEndTime()));
                spfHorario.setDhordia(getSpfDayOfWeek(recurrence.getDayOfWeek()));
                spfHorarioList.add(spfHorario);
            } catch (Exception ex) {
                logger.error("on mapRecurrence(...) - iterating", ex.getMessage());
            }
        }

        if (!CollectionUtils.isEmpty(spfHorarioList))
            spfPromocion.setHorarios(spfHorarioList);
    }

    private String getSpfDayOfWeek(String jarvisDayOfWeek) {
        if ("MONDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "1";
        if ("TUESDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "2";
        if ("WEDNESDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "3";
        if ("THURSDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "4";
        if ("FRIDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "5";
        if ("SATURDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "6";
        if ("SUNDAY".equalsIgnoreCase(jarvisDayOfWeek))
            return "7";
        return null;
    }


    private List<SPFRegla> combineDuplicateConditionRules(List<SPFRegla> spfConditionRules) {
        List<SPFRegla> spfConditionRules2 = new ArrayList<>();
        SPFRegla itemConditionRule = null;

        for (int i = 0; i < spfConditionRules.size(); i++) {
            SPFRegla conditionRule = spfConditionRules.get(i);

            if (conditionRule.getAcccode().equalsIgnoreCase("ParaTodoItem")) {
                if (itemConditionRule == null) itemConditionRule = conditionRule;
                else {
                    itemConditionRule.getCondiciones().addAll(conditionRule.getCondiciones());
                }
            } else {
                spfConditionRules2.add(conditionRule);
            }
        }
        if (itemConditionRule != null) spfConditionRules2.add(itemConditionRule);
        return spfConditionRules2;
    }

    @Autowired
    public void setJarvisAttributeHelper(JarvisAttributeHelper jarvisAttributeHelper) {
        this.jarvisAttributeHelper = jarvisAttributeHelper;
    }

    @Autowired
    public void setJarvisToSpfMappingHelper(JarvisToSpfMappingHelper jarvisToSpfMappingHelper) {
        this.jarvisToSpfMappingHelper = jarvisToSpfMappingHelper;
    }

    @Autowired
    public void setDatasource(Datasource datasource) {
        this.datasource = datasource;
    }

    @Autowired
    public void setSpfMappingHelper(SPFMappingHelper spfMappingHelper) {
        this.spfMappingHelper = spfMappingHelper;
    }

    @Autowired
    public void setMappingRestClient(MappingRestClient mappingRestClient) {
        this.mappingRestClient = mappingRestClient;
    }

    @Autowired
    public void setPubSub(PubSub pubSub) {
        this.pubSub = pubSub;
    }

    @Autowired
    public void setCustomerSegmentRestClient(CustomerSegmentRestClient customerSegmentRestClient) {
        this.customerSegmentRestClient = customerSegmentRestClient;
    }

    @Autowired
    public void setFapeBrandLookupService(FapeBrandLookupService fapeBrandLookupService) {
        this.fapeBrandLookupService = fapeBrandLookupService;
    }
}

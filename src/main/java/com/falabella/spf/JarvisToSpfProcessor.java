package com.falabella.spf;

import com.falabella.spf.constants.Constants;
import com.falabella.spf.dao.*;
import com.falabella.spf.datasource.Datasource;
import com.falabella.spf.datasource.SPFParametersLoader;
import com.falabella.spf.logger.LoggerService;
import com.falabella.spf.logger.PubSubLog;
import com.falabella.spf.map.JarvisToSpfMapper;
import com.falabella.spf.model.*;
import com.falabella.spf.model.jarvis.DiscountList;
import com.falabella.spf.model.jarvis.DiscountListOffering;
import com.falabella.spf.model.jarvis.PanguiCodes;
import com.falabella.spf.model.jarvis.Promotion;
import com.falabella.spf.model.jarvis.UpdatePanguiCodeInDL;
import com.falabella.spf.services.MappingRestClient;
import com.falabella.spf.services.PubSub;
import com.falabella.spf.soap.client.GeneraParcialWSClient;
import com.falabella.spf.utils.PanguiPromoXmlGenerator;
import com.falabella.spf.utils.SecretManagerExternalService;
import com.falabella.spf.utils.JarvisClient;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.cloud.spring.pubsub.support.BasicAcknowledgeablePubsubMessage;
import com.google.cloud.spring.pubsub.support.GcpPubSubHeaders;
import com.zaxxer.hikari.HikariDataSource;
import org.apache.commons.collections4.map.PassiveExpiringMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
//import org.springframework.cloud.gcp.pubsub.support.BasicAcknowledgeablePubsubMessage;
//import org.springframework.cloud.gcp.pubsub.support.GcpPubSubHeaders;
import org.springframework.core.env.Environment;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.falabella.spf.constants.Constants.*;
import static java.util.Objects.nonNull;

import com.falabella.spf.utils.PanguiPromoXmlGenerator;

@Component
public class JarvisToSpfProcessor {

    private final static LoggerService loggerService = new LoggerService();

    private final List<String> buAliasList;
    private final String importCampaignName;
    private final String importCampaignDefault;
    private final String duplicateCheck;
    private final boolean logIncomingPayloadEnabled;
    private final Environment environment;
    public final static Map<String, SPFParametros> spfParametrosMap = new HashMap<>();
    public final static Map<String, List<SPFAtributo>> spfAtributosMap = new HashMap<>();

    public Map<String, String> spfCampaignCodeMap = new HashMap<>();
    public Map<String, String> wsEndpointsMap = new HashMap<>();
    private JarvisPromotionReader jarvisPromotionReader;
    private JarvisToSpfMapper jarvisToSpfMapper;
    private SPFParametersLoader parametersLoader;
    private final Datasource datasource;
    private JarvisClient jarvisClient;
    private GeneraParcialWSClient generaParcialWSClient;
    private PanguiPromoXmlGenerator panguiPromoXmlGenerator;

    private PromocionDAO promocionDAO;
    private ReglaDAO reglaDAO;
    private SPFCondicionAccionDAO spfCondicionAccionDAO;
    private ListaAsociadaDAO listaAsociadaDAO;
    private CampaniaDAO campaniaDAO;
    private final AtributoDAO atributoDAO;
    private HorarioDAO horarioDAO;
    private DiscountListDAO discountListDAO;
    private DiscoutListMapDAO discoutListMapDAO;
    private MappingRestClient mappingRestClient;

    private final SecretManagerExternalService secretManagerExternalService;
    private final PubSub pubSub;
    private final Map<String, String> sellerCampaignMap = new HashMap<>();;

    private final PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<String, Long> traceMapExpirationPolicy = new PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<>(
            1, TimeUnit.DAYS);

    private final PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<String, String> eventQueueExpirationPolicy = new PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<>(
            10, TimeUnit.MINUTES);

    private final PassiveExpiringMap<String, Long> traceLogEventsMap = new PassiveExpiringMap<>(traceMapExpirationPolicy,
            Collections.synchronizedMap(new HashMap<>()));

    private final PassiveExpiringMap<String, String> inQueuueEventsMap = new PassiveExpiringMap<>(eventQueueExpirationPolicy,
            Collections.synchronizedMap(new HashMap<>()));

    @Autowired
    public JarvisToSpfProcessor(
            @Value("${import.business-unit-alias-list:tope,sope,fape,socl,tocl,facl,faco}") List<String> buAliasList,
            @Value("${import.campaign.name:tope:JARVIS-IMPORTED;facl:JARVIS-IMPORTED;fape:JARVIS-IMPORTED;faco:JARVIS-IMPORTED}") String importCampaignName,
            @Value("${import.campaign.default:JARVIS-IMPORTED}") String importCampaignDefault,
            @Value("${import.promotion.enable-duplicates-check:false}") String duplicateCheck,
            @Value("${import.logging.incoming-payload.enabled:true}") boolean logIncomingPayloadEnabled,
            Environment environment,
            Datasource datasource,
            AtributoDAO atributoDAO,
            SPFParametersLoader parametersLoader,
            @Autowired SecretManagerExternalService secretManagerExternalService,
            @Autowired PubSub pubSub) {
        this.buAliasList = buAliasList;
        this.importCampaignName = importCampaignName;
        this.importCampaignDefault = importCampaignDefault;
        this.duplicateCheck = duplicateCheck;
        this.logIncomingPayloadEnabled = logIncomingPayloadEnabled;
        this.datasource = datasource;
        this.environment = environment;
        this.atributoDAO = atributoDAO;
        this.parametersLoader = parametersLoader;
        this.secretManagerExternalService = secretManagerExternalService;
        this.pubSub = pubSub;
        init();
    }

    public void deletePromotion(SPFPromocion spfPromocion) {
        try {
            if ((spfPromocion != null) && (spfPromocion.getJarvisPanguiCode() != null)) {
                String jarvisPanguiCode = spfPromocion.getJarvisPanguiCode();
                //
                listaAsociadaDAO.deleteValidacionListaAsociadaBean(jarvisPanguiCode, spfPromocion.getSellerAlias());
                //
                spfCondicionAccionDAO.deleteClausula(jarvisPanguiCode, spfPromocion.getSellerAlias());
                //
                reglaDAO.deleteRegla(jarvisPanguiCode, spfPromocion.getSellerAlias());
                //
                promocionDAO.deletePromocion(jarvisPanguiCode, spfPromocion.getSellerAlias());
                //
                horarioDAO.deleteHorario(jarvisPanguiCode, spfPromocion.getSellerAlias());
            }
        } catch (Exception ex) {
            loggerService.logWarning("Error in deletePromotion(...) " + ex.getMessage());
        }
    }

    public static boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public void processDl(Message message) throws JsonProcessingException {
        try {
            String eventType = message.getHeaders().get(Constants.EVENT_TYPE) != null ?
                    message.getHeaders().get(Constants.EVENT_TYPE).toString() : null;
            String eventId = message.getHeaders().get(Constants.EVENT_ID) != null ?
                    message.getHeaders().get(Constants.EVENT_ID).toString() : null;
            String seller = message.getHeaders().get("seller") != null ?
                    message.getHeaders().get("seller").toString() : null;

            if (!Constants.VALID_DL_EVENTS.contains(eventType) || seller == null || (!seller.equalsIgnoreCase(FAPE) && !seller.equalsIgnoreCase(FACO))) {
                loggerService.logWarning("DL event type OR seller is not supported, type " + eventType + " seller " + seller);
                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                return;
            }

            loggerService.logIncomingEventRequest(message,
                    String.format("DL event received %s - Processing started", eventId),
                    logIncomingPayloadEnabled);

            if(eventType.equalsIgnoreCase(DL_UPDATED)){
                DiscountList jarvisDL = jarvisPromotionReader.readDLFromString((String) message.getPayload());

                if(jarvisDL.getPanguiCode() == null || jarvisDL.getPanguiCode().isBlank()) {
                    loggerService.logWarning("Ignoring DL event with no pangui code - "+ jarvisDL.getId());
                    message.getHeaders()
                            .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                            .ack();
                    return;
                }

                SPFDiscoutList spfDiscoutList = prepareSpfDlFromJarvisDl(jarvisDL);
                spfDiscoutList.setListCorr(jarvisDL.getPanguiCode());
                Boolean hasDlCode = discountListDAO.hasDlCode(spfDiscoutList.getListCorr(), seller);
                if(!hasDlCode) {
                    loggerService.logWarning("DL not found in pangui for jarvid id - "+ jarvisDL.getId()+" pangui code - " + spfDiscoutList.getListCorr());
                    message.getHeaders()
                            .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                            .ack();
                    return;
                }

                discountListDAO.deleteDiscountList(spfDiscoutList.getListCorr(), seller);
                discountListDAO.createDiscoutList(spfDiscoutList, seller);
                loggerService.logInfo("DL updated successfully for code " +spfDiscoutList.getListCorr()+ " for DL ID "+ jarvisDL.getId());

                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                return;
            } else if(Constants.VALID_DL_MAPPING_EVENTS.contains(eventType)) {
                List<DiscountListOffering> jarvisDLMappings = jarvisPromotionReader.readDLMappingFromString((String) message.getPayload());
                String discountListId = jarvisDLMappings.get(0).getDiscountListId();
                String tenant = jarvisDLMappings.get(0).getTenant();
                String token = secretManagerExternalService.getCommerceToken(seller.toUpperCase());
                DiscountList discountList = jarvisClient.getDiscountList(discountListId, tenant, seller, token);

                if(discountList == null) {
                    loggerService.logWarning("Get discount list failed for id " + discountListId);
                    message.getHeaders()
                            .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                            .ack();
                    return;
                }

                if(discountList.getPanguiCode() == null) {
                    loggerService.logWarning("Pangui code not found for DL ID " + discountListId);
                    message.getHeaders()
                            .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                            .ack();
                    return;
                }

                if(discountList.getPanguiCode() != null && !discountList.getPanguiCode().isBlank()) {
                    discountList.setPanguiCode(discountList.getPanguiCode());
                    List<SPFDiscountListMap> dlMappings = new ArrayList<>();
                    for (DiscountListOffering item : jarvisDLMappings) {
                        String sellerSku = mappingRestClient.getSellerSkus(seller, item.getOfferingId(), 0);
                        SPFDiscountListMap spfDLMap = new SPFDiscountListMap(discountList.getPanguiCode(), sellerSku, item.getDiscountValue());
                        dlMappings.add(spfDLMap);
                    }
                    if(eventType.equalsIgnoreCase(DL_MAPPING_CREATED)) {
                        for (SPFDiscountListMap spfDlMapping : dlMappings) {
                            discoutListMapDAO.createDiscoutListMap(spfDlMapping, seller);
                            loggerService.logInfo("Created DL Mapping for pangui code " +discountList.getPanguiCode()+ ", Jarvis ID "+ discountListId + ", sku "+spfDlMapping.getDlistCod());
                        }
                    } else if(eventType.equalsIgnoreCase(DL_MAPPING_DELETED)) {
                        for (SPFDiscountListMap spfDlMapping : dlMappings) {
                            discoutListMapDAO.deleteDiscountListMap(spfDlMapping.getListCorr(), spfDlMapping.getDlistCod(), seller);
                            loggerService.logInfo("Deleted DL Mapping for pangui code " +discountList.getPanguiCode()+ ", Jarvis ID "+ discountListId + ", sku "+spfDlMapping.getDlistCod());
                        }
                    }
                } else {
                    loggerService.logInfo("Pangui code not found for mapping event " + eventId+ " and Jarvis ID "+ discountListId);
                }
                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                return;
            } else {
                loggerService.logInfo("Not supported DL event, type " + eventType + "eventId "+eventId);
                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                return;
            }
        } catch(Exception ex) {
            message.getHeaders()
                    .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                    .ack();
            PubSubLog pubSubLog = loggerService.getContext(EVENT_FAILED);
            String pubSubLogStr = loggerService.writeAsString(pubSubLog);
            pubSub.postEvent(pubSubLogStr);
            loggerService.logError(ex.getMessage());
            loggerService.logSuccess(EVENTS_FAILED_LOG);
        }
        loggerService.clearLog();
    }

    public void processFull()  {
        panguiPromoXmlGenerator.generarFull(Constants.FAPE);

    }

    public void processPromtionFromController(Message message) throws JsonProcessingException {
        try {
            // NO intentes obtener headers, extrae directamente del payload
            String payload = (String) message.getPayload();

            // Default values para cuando viene del controlador (sin headers)
            String eventType = "promotionPublished";  // Default
            String eventId = UUID.randomUUID().toString();  // Generate UUID

            // Si los headers existen (viene de Pub/Sub), úsalos:
            Object eventTypeObj = message.getHeaders().get(Constants.EVENT_TYPE);
            Object eventIdObj = message.getHeaders().get(Constants.EVENT_ID);

            if (eventTypeObj != null) {
                eventType = eventTypeObj.toString();
            }
            if (eventIdObj != null) {
                eventId = eventIdObj.toString();
            }

            loggerService.logInfo("Processing event: eventType=" + eventType + ", eventId=" + eventId);

            if (!Constants.VALID_PROMOTION_EVENTS.contains(eventType)) {
                loggerService.logWarning("Invalid event type: " + eventType);
                return;
            }


            List<Promotion> jarvisPromotions = jarvisPromotionReader.readPromoitonFromString((String) payload);
            List<SPFPromocion> spfPromotions = jarvisToSpfMapper.mapToSpf(jarvisPromotions, eventType);

            if (spfPromotions.isEmpty()) {
                loggerService.logWarning("No promotions to process (all were skipped or unsupported). Acking message.");
//                message.getHeaders()
//                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
//                        .ack();
                return;
            }


            // Save spf promotions
            for (SPFPromocion spfPromocion : spfPromotions) {
                Boolean isNewPromotion = true;
                String panguiCode = spfPromocion.getJarvisPanguiCode();
                String panguiUsrCode = spfPromocion.getJarvisPanguiUserCode();
                String promotionId = spfPromocion.getJarvisId();
                String promotionTenant = spfPromocion.getTenant();

                long updatedTime = spfPromocion.getPrmfechamod().getTime();
                String cacheKey = promotionTenant + "::" + promotionId;
                String isInQueue = inQueuueEventsMap.get(cacheKey);
                Long traceLogDate = traceLogEventsMap.get(cacheKey);

                if (nonNull(traceLogDate)) {
                    long inCacheUpdatedTime = traceLogDate.longValue();
                    if (inCacheUpdatedTime >= updatedTime) {
                        loggerService.logWarning("Promotion update event is old compared to cache data, last updated time is " + inCacheUpdatedTime);
//                        message.getHeaders()
//                                .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
//                                .ack();
                        return;
                    }
                }

                if (nonNull(isInQueue)) {
                    loggerService.logWarning("Promotion update is already in queue, rejecting current update for Jarvis id" + promotionId);
//                    message.getHeaders()
//                            .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
//                            .nack();
                    return;
                }

//                message.getHeaders()
//                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
//                        .ack();
                traceLogEventsMap.put(cacheKey, updatedTime);
                inQueuueEventsMap.put(cacheKey, "true");
                try {
                    if ((panguiCode != null) && (panguiUsrCode != null)) {
                        if (duplicateCheck.equalsIgnoreCase("true")) {
                            List<String> prmcodes = promocionDAO.getAllPromoCodes(panguiUsrCode, spfPromocion.getSellerAlias());
                            if (prmcodes.size() > 0) {
                                if (prmcodes.size() > 1)
                                    loggerService.logWarning("Duplicate promotions found for pangui code " + panguiUsrCode);
                                isNewPromotion = false;
                                spfPromocion.setJarvisPanguiCode(prmcodes.get(0));
                            }
                        } else {
                            isNewPromotion = false;
                        }
                        if (!isNewPromotion) deletePromotion(spfPromocion);
                    }

                    String spfCampaignCode = getSpfCampaignCode(spfPromocion.getSellerAlias());
                    if (StringUtils.hasLength(spfCampaignCode)) {
                        spfPromocion.setCampcode(spfCampaignCode);
                        promocionDAO.createPromocion(spfPromocion);
                        for (SPFRegla spfRegla : spfPromocion.getReglas()) {
                            if (spfRegla.getAcccode() != null) {
                                spfRegla.setPrmcode(spfPromocion.getPrmcode());
                                reglaDAO.createRegla(spfRegla, spfPromocion.getSellerAlias());
                                boolean hasOrRule = spfRegla.getCondiciones().stream().anyMatch(condition
                                        -> condition.getCondlogic().equalsIgnoreCase(PANGUI_OR));
                                for (SPFCondicionAccion spfCondicion : spfRegla.getCondiciones()) {
                                    if (hasOrRule == true && (spfCondicion.getCondlogic() == null || !spfCondicion.getCondlogic().equalsIgnoreCase(PANGUI_OR))) {
                                        spfCondicion.setCondlogic(PANGUI_AND);
                                    } else if (hasOrRule == false && spfCondicion.getCondlogic().equalsIgnoreCase(PANGUI_AND)) {
                                        spfCondicion.setCondlogic("");
                                    }
                                    if (spfCondicion.getCondvariab() != null) {
                                        updateDiscountList(spfPromocion, spfCondicion);
                                        spfCondicion.setPrmcode(spfPromocion.getPrmcode());
                                        spfCondicion.setRegcorr(spfRegla.getRegcorr());
                                        spfCondicionAccionDAO.createCondicionAccion(spfCondicion, spfPromocion.getSellerAlias());
                                        SPFListaAsociada spfListaAsociada = spfCondicion.getLista();
                                        if (spfListaAsociada != null && spfListaAsociada.getCodigos() != null
                                                && spfListaAsociada.getCodigos().size() > 0) {
                                            spfListaAsociada.setPrmcode(spfPromocion.getPrmcode());
                                            spfListaAsociada.setRegcorr(spfRegla.getRegcorr());
                                            spfListaAsociada.setCondcorr(spfCondicion.getCondcorr());
                                            listaAsociadaDAO.createValidacionListaAsociada(spfCondicion.getLista(), spfPromocion.getSellerAlias());
                                        }
                                    }
                                }
                            }
                        }

                        if (!CollectionUtils.isEmpty(spfPromocion.getHorarios())) {
                            for (SPFHorario spfHorario : spfPromocion.getHorarios()) {
                                try {
                                    spfHorario.setPrmcode(spfPromocion.getPrmcode());
                                    horarioDAO.createHorario(spfHorario, spfPromocion.getSellerAlias());
                                } catch (Exception ex) {
                                    loggerService.logWarning("Error while saving recurrence.");
                                }
                            }
                        }

                        loggerService.logInfo("Promotion loaded in Pangui DB.");

                        // Update pangui codes isNewPromotion
                        if (false) {
                            PanguiCodes panguiCodes = new PanguiCodes(spfPromocion.getPrmcode(),
                                    spfPromocion.getPrmcodusr(), spfPromocion.getPrmnomb(), spfPromocion.getPrmdescrip());
                            String token = secretManagerExternalService
                                    .getCommerceToken(spfPromocion.getSellerAlias().toUpperCase());
                            jarvisClient.updatePanguiCodes(panguiCodes, spfPromocion.getJarvisId(), spfPromocion.getTenant(),
                                    spfPromocion.getSellerAlias().toUpperCase(), token);
                            loggerService.logInfo("Pangui codes updated in jarvis.");

                            loggerService.setPromotionData(panguiCodes.getPanguiCode(), panguiCodes.getPanguiUserCode(), spfPromocion.getJarvisId(), spfPromocion.getSellerAlias());
                            PubSubLog pubSubLog = loggerService.getContext(EVENT_RECEIVED);
                            if (panguiCodes.getPanguiCode() != null && panguiCodes.getPanguiUserCode() != null) {
                                String pubSubLogStr = loggerService.writeAsString(pubSubLog);
                                pubSub.postEvent(pubSubLogStr);
                            }
                        }

                        // Generate Partial file
                        if (!(spfPromocion.getSellerAlias().equalsIgnoreCase(Constants.TOPE)
                                || spfPromocion.getSellerAlias().equalsIgnoreCase(Constants.FAPE)
                                || spfPromocion.getSellerAlias().equalsIgnoreCase("FACO")
                                || spfPromocion.getSellerAlias().equalsIgnoreCase("FACL"))) {
                            String uri = wsEndpointsMap.get(spfPromocion.getSellerAlias());
                            generaParcialWSClient.generaParcial(spfPromocion.getPrmcodusr(), spfPromocion.getUsucode(),
                                    uri);
                        } else {
                            loggerService.logInfo("Partial generation skipped.");
                        }

                        //Long prmcode = Long.parseLong(spfPromocion.getPrmcode());
                        //panguiPromoXmlGenerator.generarParcial(spfPromocion.getSellerAlias(), prmcode,"activar");

                        PubSubLog pubSubLog = loggerService.getContext(EVENT_PROCESSED);
                        Boolean anyErrors = pubSubLog.getError() != null && !pubSubLog.getError().isEmpty();
                        if (anyErrors) {
                            pubSubLog.setEventType(EVENT_FAILED);
                        }
                        String pubSubLogStr = loggerService.writeAsString(pubSubLog);
                        pubSub.postEvent(pubSubLogStr);
                        String logMessage = anyErrors ? EVENTS_FAILED_LOG : EVENTS_COMPLETED_LOG;
                        loggerService.logSuccess(logMessage);
                        inQueuueEventsMap.remove(cacheKey);
                    }
                } catch (Exception ex) {
                    deletePromotion(spfPromocion);
                    PubSubLog pubSubLog = loggerService.getContext(EVENT_FAILED);
                    String pubSubLogStr = loggerService.writeAsString(pubSubLog);
                    pubSub.postEvent(pubSubLogStr);
                    loggerService.logError(ex.getMessage());
                    loggerService.logSuccess(EVENTS_FAILED_LOG);
                    inQueuueEventsMap.remove(cacheKey);
                }
            }
            if (spfPromotions.isEmpty()) {
//                message.getHeaders()
//                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
//                        .ack();
            }
        } catch (Exception ex) {
//            message.getHeaders()
//                    .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
//                    .ack();
            PubSubLog pubSubLog = loggerService.getContext(EVENT_FAILED);
            String pubSubLogStr = loggerService.writeAsString(pubSubLog);
            pubSub.postEvent(pubSubLogStr);
            loggerService.logError(ex.getMessage());
            loggerService.logSuccess(EVENTS_FAILED_LOG);
        }
        loggerService.clearLog();
    }

    public void processPromtion(Message message) throws JsonProcessingException {
        try {
            String eventType = message.getHeaders().get(Constants.EVENT_TYPE).toString();
            String eventId = message.getHeaders().get(Constants.EVENT_ID).toString();

            if (!Constants.VALID_PROMOTION_EVENTS.contains(eventType)) {
                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                return;
            }

            loggerService.logIncomingEventRequest(message,
                    String.format("Promotion event received %s - Processing started", eventId),
                    logIncomingPayloadEnabled);

            List<Promotion> jarvisPromotions = jarvisPromotionReader.readPromoitonFromString((String) message.getPayload());
            List<SPFPromocion> spfPromotions = jarvisToSpfMapper.mapToSpf(jarvisPromotions, eventType);

            if (spfPromotions.isEmpty()) {
                loggerService.logWarning("No promotions to process (all were skipped or unsupported). Acking message.");
                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                return;
            }


            // Save spf promotions
            for (SPFPromocion spfPromocion : spfPromotions) {
                Boolean isNewPromotion = true;
                String panguiCode = spfPromocion.getJarvisPanguiCode();
                String panguiUsrCode = spfPromocion.getJarvisPanguiUserCode();
                String promotionId = spfPromocion.getJarvisId();
                String promotionTenant = spfPromocion.getTenant();

                long updatedTime = spfPromocion.getPrmfechamod().getTime();
                String cacheKey = promotionTenant + "::" + promotionId;
                String isInQueue = inQueuueEventsMap.get(cacheKey);
                Long traceLogDate = traceLogEventsMap.get(cacheKey);

                if (nonNull(traceLogDate)) {
                    long inCacheUpdatedTime = traceLogDate.longValue();
                    if (inCacheUpdatedTime >= updatedTime) {
                        loggerService.logWarning("Promotion update event is old compared to cache data, last updated time is " + inCacheUpdatedTime);
                        message.getHeaders()
                                .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                                .ack();
                        return;
                    }
                }

                if (nonNull(isInQueue)) {
                    loggerService.logWarning("Promotion update is already in queue, rejecting current update for Jarvis id" + promotionId);
                    message.getHeaders()
                            .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                            .nack();
                    return;
                }

                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
                traceLogEventsMap.put(cacheKey, updatedTime);
                inQueuueEventsMap.put(cacheKey, "true");
                try {
                    if ((panguiCode != null) && (panguiUsrCode != null)) {
                        if (duplicateCheck.equalsIgnoreCase("true")) {
                            List<String> prmcodes = promocionDAO.getAllPromoCodes(panguiUsrCode, spfPromocion.getSellerAlias());
                            if (prmcodes.size() > 0) {
                                if (prmcodes.size() > 1)
                                    loggerService.logWarning("Duplicate promotions found for pangui code " + panguiUsrCode);
                                isNewPromotion = false;
                                spfPromocion.setJarvisPanguiCode(prmcodes.get(0));
                            }
                        } else {
                            isNewPromotion = false;
                        }
                        if (!isNewPromotion) deletePromotion(spfPromocion);
                    }

                    String spfCampaignCode = getSpfCampaignCode(spfPromocion.getSellerAlias());
                    if (StringUtils.hasLength(spfCampaignCode)) {
                        spfPromocion.setCampcode(spfCampaignCode);
                        promocionDAO.createPromocion(spfPromocion);
                        for (SPFRegla spfRegla : spfPromocion.getReglas()) {
                            if (spfRegla.getAcccode() != null) {
                                spfRegla.setPrmcode(spfPromocion.getPrmcode());
                                reglaDAO.createRegla(spfRegla, spfPromocion.getSellerAlias());
                                boolean hasOrRule = spfRegla.getCondiciones().stream().anyMatch(condition
                                        -> condition.getCondlogic().equalsIgnoreCase(PANGUI_OR));
                                for (SPFCondicionAccion spfCondicion : spfRegla.getCondiciones()) {
                                    if (hasOrRule == true && (spfCondicion.getCondlogic() == null || !spfCondicion.getCondlogic().equalsIgnoreCase(PANGUI_OR))) {
                                        spfCondicion.setCondlogic(PANGUI_AND);
                                    } else if (hasOrRule == false && spfCondicion.getCondlogic().equalsIgnoreCase(PANGUI_AND)) {
                                        spfCondicion.setCondlogic("");
                                    }
                                    if (spfCondicion.getCondvariab() != null) {
                                        updateDiscountList(spfPromocion, spfCondicion);
                                        spfCondicion.setPrmcode(spfPromocion.getPrmcode());
                                        spfCondicion.setRegcorr(spfRegla.getRegcorr());
                                        spfCondicionAccionDAO.createCondicionAccion(spfCondicion, spfPromocion.getSellerAlias());
                                        SPFListaAsociada spfListaAsociada = spfCondicion.getLista();
                                        if (spfListaAsociada != null && spfListaAsociada.getCodigos() != null
                                                && spfListaAsociada.getCodigos().size() > 0) {
                                            spfListaAsociada.setPrmcode(spfPromocion.getPrmcode());
                                            spfListaAsociada.setRegcorr(spfRegla.getRegcorr());
                                            spfListaAsociada.setCondcorr(spfCondicion.getCondcorr());
                                            listaAsociadaDAO.createValidacionListaAsociada(spfCondicion.getLista(), spfPromocion.getSellerAlias());
                                        }
                                    }
                                }
                            }
                        }

                        if (!CollectionUtils.isEmpty(spfPromocion.getHorarios())) {
                            for (SPFHorario spfHorario : spfPromocion.getHorarios()) {
                                try {
                                    spfHorario.setPrmcode(spfPromocion.getPrmcode());
                                    horarioDAO.createHorario(spfHorario, spfPromocion.getSellerAlias());
                                } catch (Exception ex) {
                                    loggerService.logWarning("Error while saving recurrence.");
                                }
                            }
                        }

                        loggerService.logInfo("Promotion loaded in Pangui DB.");

                        // Update pangui codes
                        if (isNewPromotion) {
                            PanguiCodes panguiCodes = new PanguiCodes(spfPromocion.getPrmcode(),
                                    spfPromocion.getPrmcodusr(), spfPromocion.getPrmnomb(), spfPromocion.getPrmdescrip());

                            String token = secretManagerExternalService
                                    .getCommerceToken(spfPromocion.getSellerAlias().toUpperCase());

                            jarvisClient.updatePanguiCodes(panguiCodes, spfPromocion.getJarvisId(), spfPromocion.getTenant(),
                                    spfPromocion.getSellerAlias().toUpperCase(), token);

                            loggerService.logInfo("Pangui codes updated in jarvis.");

                            loggerService.setPromotionData(panguiCodes.getPanguiCode(), panguiCodes.getPanguiUserCode(), spfPromocion.getJarvisId(), spfPromocion.getSellerAlias());
                            PubSubLog pubSubLog = loggerService.getContext(EVENT_RECEIVED);
                            if (panguiCodes.getPanguiCode() != null && panguiCodes.getPanguiUserCode() != null) {
                                String pubSubLogStr = loggerService.writeAsString(pubSubLog);
                                pubSub.postEvent(pubSubLogStr);
                            }
                        }

                        // Generate Partial file
                        if (!(spfPromocion.getSellerAlias().equalsIgnoreCase(Constants.TOPE)
                                || spfPromocion.getSellerAlias().equalsIgnoreCase(Constants.FAPE)
                                || spfPromocion.getSellerAlias().equalsIgnoreCase("FACO")
                                || spfPromocion.getSellerAlias().equalsIgnoreCase("FACL"))) {

                            if (spfPromocion.getSellerAlias().equalsIgnoreCase("TOCL")) {
                                Long prmcode = Long.parseLong(spfPromocion.getPrmcode());
                                panguiPromoXmlGenerator.generarParcial(spfPromocion.getSellerAlias(), prmcode,"activar");

                            } else {
                                String uri = wsEndpointsMap.get(spfPromocion.getSellerAlias());
                                generaParcialWSClient.generaParcial(spfPromocion.getPrmcodusr(), spfPromocion.getUsucode(), uri);
                            }

                        } else {
                            loggerService.logInfo("Partial generation skipped.");
                        }


                        PubSubLog pubSubLog = loggerService.getContext(EVENT_PROCESSED);
                        Boolean anyErrors = pubSubLog.getError() != null && !pubSubLog.getError().isEmpty();
                        if (anyErrors) {
                            pubSubLog.setEventType(EVENT_FAILED);
                        }
                        String pubSubLogStr = loggerService.writeAsString(pubSubLog);
                        pubSub.postEvent(pubSubLogStr);
                        String logMessage = anyErrors ? EVENTS_FAILED_LOG : EVENTS_COMPLETED_LOG;
                        loggerService.logSuccess(logMessage);
                        inQueuueEventsMap.remove(cacheKey);
                    }
                } catch (Exception ex) {
                    deletePromotion(spfPromocion);
                    PubSubLog pubSubLog = loggerService.getContext(EVENT_FAILED);
                    String pubSubLogStr = loggerService.writeAsString(pubSubLog);
                    pubSub.postEvent(pubSubLogStr);
                    loggerService.logError(ex.getMessage());
                    loggerService.logSuccess(EVENTS_FAILED_LOG);
                    inQueuueEventsMap.remove(cacheKey);
                }
            }
            if (spfPromotions.isEmpty()) {
                message.getHeaders()
                        .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                        .ack();
            }
        } catch (Exception ex) {
            message.getHeaders()
                    .get(GcpPubSubHeaders.ORIGINAL_MESSAGE, BasicAcknowledgeablePubsubMessage.class)
                    .ack();
            PubSubLog pubSubLog = loggerService.getContext(EVENT_FAILED);
            String pubSubLogStr = loggerService.writeAsString(pubSubLog);
            pubSub.postEvent(pubSubLogStr);
            loggerService.logError(ex.getMessage());
            loggerService.logSuccess(EVENTS_FAILED_LOG);
        }
        loggerService.clearLog();
    }
    private void init() {
        loadSpfParameters();
        loadSpfAttributes();
        loadWSEndpoints();
        loadCampaignCodes();
    }

    private void updateDiscountList(SPFPromocion spfPromocion, SPFCondicionAccion spfCondicion) {
        try {
            if ((spfPromocion.getSellerAlias().equalsIgnoreCase(FACO) ||
                    spfPromocion.getSellerAlias().equalsIgnoreCase(FAPE)) && DISCOUNT_LIST.equals(spfCondicion.getCondvariab())) {

                String discountListId = spfCondicion.getCondvalor();
                String token = secretManagerExternalService
                        .getCommerceToken(spfPromocion.getSellerAlias().toUpperCase());
                DiscountList discountList = jarvisClient.getDiscountList(discountListId, spfPromocion.getTenant(), spfPromocion.getSellerAlias(), token);
                if(discountList != null && discountList.getPanguiCode() == null){

                    SPFDiscoutList spfDiscoutList = prepareSpfDlFromJarvisDl(discountList);
                    discountListDAO.createDiscoutList(spfDiscoutList, spfPromocion.getSellerAlias());
                    loggerService.logInfo("Generated DL code " +spfDiscoutList.getListCorr()+ " for DL ID "+ discountListId);

                    UpdatePanguiCodeInDL updatePanguiCodeInDL = new UpdatePanguiCodeInDL();
                    updatePanguiCodeInDL.setPanguiCode(spfDiscoutList.getListCorr());
                    jarvisClient.updatePanguiCodeInDl(discountListId, updatePanguiCodeInDL, spfPromocion.getTenant(), spfPromocion.getSellerAlias(), token);

                    List<SPFDiscountListMap> spfDlMappings = jarvisClient.getDiscountListMapping(discountListId, spfDiscoutList.getListCorr(), spfPromocion.getSellerAlias(), spfPromocion.getTenant(), token);
                    if (spfDlMappings == null) {
                        throw new IllegalStateException("Could not get DL mappings for Jarvis ID " + discountListId);
                    }
                    java.util.Set<String> insertedSkus = new java.util.HashSet<>();
                    int duplicated = 0, failed = 0;
                    for (SPFDiscountListMap spfDlMapping : spfDlMappings) {
                        if (!insertedSkus.add(spfDlMapping.getDlistCod())) {
                            duplicated++;
                            // logWarnOnly: a duplicated SKU is expected and must not mark the promotion as failed
                            loggerService.logWarnOnly("Duplicated SKU " + spfDlMapping.getDlistCod() + " skipped in DL " + spfDiscoutList.getListCorr());
                            continue;
                        }
                        try {
                            discoutListMapDAO.createDiscoutListMap(spfDlMapping, spfPromocion.getSellerAlias());
                        } catch (Exception rowEx) {
                            failed++;
                            loggerService.logWarning("Could not save SKU " + spfDlMapping.getDlistCod() + " in DL " + spfDiscoutList.getListCorr() + ": " + rowEx.getMessage());
                        }
                    }
                    loggerService.logInfo("Saved DL Mapping for pangui code " +spfDiscoutList.getListCorr()+ " and Jarvis ID "+ discountListId
                            + " (received=" + spfDlMappings.size() + ", saved=" + (insertedSkus.size() - failed) + ", duplicated=" + duplicated + ", failed=" + failed + ")");

                    spfCondicion.setCondvalor(spfDiscoutList.getListCorr());
                } else if(discountList != null) {
                    spfCondicion.setCondvalor(discountList.getPanguiCode());
                    loggerService.logInfo("Saved Existing DL code " +discountList.getPanguiCode()+ " for DL ID "+ discountListId);
                }
                if(discountList == null)  {
                    loggerService.logWarning("Get discount list failed for id " + discountListId);
                }
            }
        } catch (Exception ex) {
            loggerService.logWarning("Error while updating discount list " + ex.getMessage());
        }
    }

    private SPFDiscoutList prepareSpfDlFromJarvisDl(DiscountList discountList) {
        SPFDiscoutList spfDiscoutList = new SPFDiscoutList();
        spfDiscoutList.setListEstado("V");
        spfDiscoutList.setListTipo("N");
        spfDiscoutList.setListVarCod("sku");
        spfDiscoutList.setListVarValun("S");
        String discountType = discountList.getDiscountType();
        if (AMOUNT_OF_DISCOUNT_VALUE.equals(discountType))
            spfDiscoutList.setListVarValOr(SIMPLE_DISCOUNT);
        if (PERCENTAGE_OFF_DISCOUNT_VALUE.equals(discountType))
            spfDiscoutList.setListVarValOr(PERCENTAGE_OFF);
        if (FIXED_PRICE_DISCOUNT_VALUE.equals(discountType))
            spfDiscoutList.setListVarValOr(FIXED_PRICE);
        spfDiscoutList.setJarvisId(discountList.getName());
        return spfDiscoutList;
    }

    private String getSpfCampaignCode(String seller) {
        String campaignCode = sellerCampaignMap.get(seller);
        if (!StringUtils.hasLength(campaignCode)) {
            if ("facl".equalsIgnoreCase(seller)  || "faco".equalsIgnoreCase(seller) ) {
                loggerService.logWarning("No campaign code found for seller " + seller + ". Using default campaign " + importCampaignDefault);
                return importCampaignDefault;
            }
            loggerService.logWarning("No campaign code found for seller " + seller);
            return null;
        }
        return campaignCode;
    }

    private void loadCampaignCodes() {
        String[] sellerCampaignNamePairs = importCampaignName.split(";");
        for (String pair : sellerCampaignNamePairs) {
            String[] keyValue = pair.split(":", 2);
            if (keyValue.length == 2) {
                sellerCampaignMap.put(keyValue[0].trim(),  keyValue[1].trim());
            }
        }
        loggerService.logInfo("Loaded campaign codes: " + sellerCampaignMap);
    }

    private void loadSpfParameters() {
        for (String bu : buAliasList) {
            try {
                HikariDataSource hikariDataSource = datasource.getDatasources().get(bu + "spf");
                if (hikariDataSource != null) {
                    SPFParametros spfParametros = parametersLoader.recargaParametros(bu);
                    spfParametrosMap.put(bu, spfParametros);
                }
            } catch (Exception ex) {
                spfParametrosMap.put(bu, new SPFParametros());
                loggerService.logWarning(ex.getMessage());
            }
        }
    }

    private void loadSpfAttributes() {
        for (String bu : buAliasList) {
            try {
                HikariDataSource hikariDataSource = datasource.getDatasources().get(bu + "spf");
                if (hikariDataSource == null) {
                    loggerService.logWarning("No SPF datasource found for seller " + bu + " using datasource key " + bu + "spf");
                    continue;
                }
                List<SPFAtributo> spfAtributoList = atributoDAO.findAll(bu);
                if (spfAtributoList == null || spfAtributoList.isEmpty()) {
                    loggerService.logWarning("Loaded 0 SPF attributes for seller " + bu + " from datasource " + bu + "spf");
                } else {
                    loggerService.logInfo("Loaded " + spfAtributoList.size() + " SPF attributes for seller " + bu + " from datasource " + bu + "spf");
                }
                spfAtributosMap.put(bu, spfAtributoList);
            } catch (Exception ex) {
                loggerService.logWarning(ex.getMessage());
            }
        }
    }

    private void loadWSEndpoints() {
        for (String bu : buAliasList) {
            String propertyName = String.format("import.generation-xml-file-ws-url.%s", bu);
            String value = environment.getProperty(propertyName);
            if (StringUtils.hasLength(value)) {
                wsEndpointsMap.put(bu, value);
            }
        }
    }

    @Autowired
    public void setJarvisPromotionReader(JarvisPromotionReader jarvisPromotionReader) {
        this.jarvisPromotionReader = jarvisPromotionReader;
    }

    @Autowired
    public void setJarvisToSpfMapper(JarvisToSpfMapper jarvisToSpfMapper) {
        this.jarvisToSpfMapper = jarvisToSpfMapper;
    }

    @Autowired
    public void setJarvisClient(JarvisClient jarvisClient) {
        this.jarvisClient = jarvisClient;
    }

    @Autowired
    public void setGeneraParcialWSClient(GeneraParcialWSClient generaParcialWSClient) {
        this.generaParcialWSClient = generaParcialWSClient;
    }

    @Autowired
    public void setPromocionDAO(PromocionDAO promocionDAO) {
        this.promocionDAO = promocionDAO;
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
    public void setCampaniaDAO(CampaniaDAO campaniaDAO) {
        this.campaniaDAO = campaniaDAO;
    }

    @Autowired
    public void setParametersLoader(SPFParametersLoader parametersLoader) {
        this.parametersLoader = parametersLoader;
    }

    @Autowired
    public void setHorarioDAO(HorarioDAO horarioDAO) {
        this.horarioDAO = horarioDAO;
    }

    @Autowired
    public void setDiscountListDAO(DiscountListDAO discountListDAO) {
        this.discountListDAO = discountListDAO;
    }

    @Autowired
    public void setDiscoutListMapDAO(DiscoutListMapDAO discoutListMapDAO) {
        this.discoutListMapDAO = discoutListMapDAO;
    }

    @Autowired
    public void setMappingRestClient(MappingRestClient mappingRestClient) {
        this.mappingRestClient = mappingRestClient;
    }

    @Autowired
    public void setPanguiPromoXmlGenerator(PanguiPromoXmlGenerator panguiPromoXmlGenerator) {
        this.panguiPromoXmlGenerator = panguiPromoXmlGenerator;
    }
}



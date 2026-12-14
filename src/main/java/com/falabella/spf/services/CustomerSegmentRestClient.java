package com.falabella.spf.services;

import com.falabella.spf.logger.LoggerService;
import com.falabella.spf.model.jarvis.CustomerSegmentResponse;
import com.falabella.spf.utils.SecretManagerExternalService;
import org.apache.commons.collections4.map.PassiveExpiringMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class CustomerSegmentRestClient {

    private final LoggerService loggerService = new LoggerService();

    private final RestTemplate restTemplate;
    private final SecretManagerExternalService secretManagerExternalService;

    @Value("${import.customer-segment-url:http://localhost:8089/v1/segments/{segmentId}/customers}")
    private String customerSegmentUrl;

    // Caché en memoria por 1 hora para evitar consultas redundantes del mismo segmento
    private final PassiveExpiringMap<String, List<String>> segmentRutsCache =
            new PassiveExpiringMap<>(new PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<>(1, TimeUnit.HOURS),
                    Collections.synchronizedMap(new HashMap<>()));

    @Autowired
    public CustomerSegmentRestClient(RestTemplate restTemplate,
                                    @Autowired(required = false) SecretManagerExternalService secretManagerExternalService) {
        this.restTemplate = restTemplate;
        this.secretManagerExternalService = secretManagerExternalService;
    }

    /**
     * Obtiene la lista de RUTs asociados a un segmento.
     *
     * @param segmentId Identificador o nombre del segmento en Jarvis
     * @param seller    Alias del seller (ej. TOPE, FACL, FACO, FAPE)
     * @param tenant    Tenant ID de Jarvis
     * @return Lista de RUTs / identificadores de clientes
     */
    public List<String> getRutsBySegmentId(String segmentId, String seller, String tenant) {
        if (!StringUtils.hasLength(segmentId)) {
            return Collections.emptyList();
        }

        String safeSeller = seller != null ? seller.toUpperCase() : "DEFAULT";
        String cacheKey = safeSeller + "::" + segmentId;

        List<String> cachedRuts = segmentRutsCache.get(cacheKey);
        if (cachedRuts != null && !cachedRuts.isEmpty()) {
            loggerService.logInfo("[SEGMENT-TRACE] Retornando RUTs desde caché para segmento: " + segmentId + " (cantidad: " + cachedRuts.size() + ")");
            return cachedRuts;
        }

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            // Obtener token OAuth si SecretManager está disponible
            String token = "";
            if (secretManagerExternalService != null) {
                try {
                    token = secretManagerExternalService.getCommerceToken(safeSeller);
                    if (token != null && token.startsWith("Bearer ")) {
                        token = token.substring(7);
                    }
                } catch (Exception ex) {
                    loggerService.logWarnOnly("[SEGMENT-TRACE] Token de Secret Manager no disponible (modo local o desarrollo): " + ex.getMessage());
                }
            }

            if (StringUtils.hasLength(token)) {
                headers.setBearerAuth(token);
            }

            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

            Map<String, String> uriParams = new HashMap<>();
            uriParams.put("segmentId", segmentId);
            uriParams.put("seller", safeSeller);
            uriParams.put("tenant", tenant != null ? tenant : "");

            loggerService.logInfo("[SEGMENT-TRACE] Consultando API de segmentos: URL=" + customerSegmentUrl + " segmentId=" + segmentId + " seller=" + safeSeller);

            ResponseEntity<CustomerSegmentResponse> response = restTemplate.exchange(
                    customerSegmentUrl,
                    HttpMethod.GET,
                    requestEntity,
                    CustomerSegmentResponse.class,
                    uriParams
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                List<String> ruts = response.getBody().getRuts();
                if (ruts != null && !ruts.isEmpty()) {
                    segmentRutsCache.put(cacheKey, ruts);
                    loggerService.logInfo("[SEGMENT-TRACE] Segmento " + segmentId + " resuelto exitosamente con " + ruts.size() + " RUTs.");
                    return ruts;
                }
            }
            loggerService.logWarning("[SEGMENT-TRACE] Respuesta vacía o sin RUTs para segmento: " + segmentId);
        } catch (Exception ex) {
            loggerService.logError("[SEGMENT-TRACE] Error consultando API de segmentos (" + segmentId + "): " + ex.getMessage());
        }

        return Collections.emptyList();
    }

    public void setCustomerSegmentUrl(String customerSegmentUrl) {
        this.customerSegmentUrl = customerSegmentUrl;
    }
}

package com.falabella.spf.services;

import com.falabella.spf.logger.LoggerService;
import com.falabella.spf.utils.SecretManagerExternalService;
import lombok.SneakyThrows;
import org.apache.commons.collections4.map.PassiveExpiringMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestTemplate;

import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.falabella.spf.constants.Constants.*;
import static java.util.Objects.nonNull;

@Component
public class MappingRestClient {
    private final static LoggerService loggerService = new LoggerService();
    private RestTemplate restTemplate;
    private String getSellerSkusUrl;
    private String getSellerBrandIdUrl;
    private final SecretManagerExternalService secretManagerExternalService;

    private final PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<String, String> skuMapExpirationPolicy = new PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<>(
            4, TimeUnit.HOURS);

    private final PassiveExpiringMap<String, String> skuMap = new PassiveExpiringMap<>(skuMapExpirationPolicy, 
            Collections.synchronizedMap(new HashMap<>()));

    private final PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<String, List<String>> brandMapExpirationPolicy =
            new PassiveExpiringMap.ConstantTimeToLiveExpirationPolicy<>(4, TimeUnit.HOURS);

    private final PassiveExpiringMap<String, List<String>> brandMap =
            new PassiveExpiringMap<>(brandMapExpirationPolicy, Collections.synchronizedMap(new HashMap<>()));

    @Autowired
    public MappingRestClient(@Autowired SecretManagerExternalService secretManagerExternalService) {
        this.secretManagerExternalService = secretManagerExternalService;
    }

    @SneakyThrows
    public String getSellerSkus(String operatorCode, String platformSkuId, int retryCount) {
        Map<String, String> uriVariables = new HashMap<>();
        try {
            String cacheKey = operatorCode + "::" + platformSkuId;
            String cachedSku = skuMap.get(cacheKey);
            if (nonNull(cachedSku)) {
                loggerService.logInfo("Returning cached sku mapping for "+cachedSku);
                return cachedSku;
            }

            String sellerChannel = getSellerChannel(operatorCode);
            uriVariables.put("operatorCode", operatorCode);
            uriVariables.put("sellerChannel", sellerChannel);
            uriVariables.put("platformSkuId", platformSkuId);
            String token = secretManagerExternalService.getMapperToken(operatorCode.toUpperCase());
            if (!token.isEmpty()) token = token.split("Bearer ")[1];

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(token);
            HttpEntity requestEntity = new HttpEntity<>(headers);

            ResponseEntity<SellerSkuResponse> sellerSkuResponse = restTemplate.exchange(getSellerSkusUrl, HttpMethod.GET,
                    requestEntity, SellerSkuResponse.class, uriVariables);
            if (sellerSkuResponse.getBody().getSkus().size() > 1) {
                loggerService.logWarnOnly("getSellerSkus: offeringId=" + platformSkuId + " maps to "
                        + sellerSkuResponse.getBody().getSkus().size() + " sellerSkus, only the first is used: "
                        + sellerSkuResponse.getBody().getSkus().stream().map(x -> x.getSellerSkuId()).collect(java.util.stream.Collectors.toList()));
            }
            if (StringUtils.hasLength(sellerSkuResponse.getBody().getSkus().get(0).getSellerSkuId())) {
                String sellerSku = sellerSkuResponse.getBody().getSkus().get(0).getSellerSkuId();
                skuMap.put(cacheKey, sellerSku);
                return sellerSku;
            }
            loggerService.logWarning("getSellerSkus: mapper responded without sellerSkuId, " + skuErrorContext(uriVariables, retryCount));
        } catch (Exception ex) {
            String detail = skuErrorContext(uriVariables, retryCount) + ", " + describe(ex);
            loggerService.logWarnOnly("Error in getSellerSkus(...) - " + detail);
            if (isUnauthorized(ex) && retryCount < API_RETRY_LIMIT) {
                loggerService.logInfo("Token expired (401), refreshing token and retrying getSellerSkus...");
                secretManagerExternalService.invalidateToken(operatorCode);
                return getSellerSkus(operatorCode, platformSkuId, retryCount + 1);
            }
            if (Arrays.stream(SKU_MAPPER_API_RETRIABLE_ERRORS).anyMatch(String.valueOf(ex.getMessage())::contains) && retryCount < API_RETRY_LIMIT) {
                loggerService.logInfo("Retrying failed API in " + RETRY_API_DELAY_IN_SECONDS + " seconds");
                try {
                    TimeUnit.SECONDS.sleep(RETRY_API_DELAY_IN_SECONDS);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
                return getSellerSkus(operatorCode, platformSkuId, retryCount + 1);
            }
            loggerService.logWarning("Error in getSellerSkus(...) - " + detail);
        }
        return platformSkuId;
    }

    // Never logs the token; shows which path vars were sent (null/blank = dato que no viajo) and the final URL.
    private String skuErrorContext(Map<String, String> vars, int retryCount) {
        String expanded;
        try {
            expanded = String.valueOf(restTemplate.getUriTemplateHandler().expand(getSellerSkusUrl, vars));
        } catch (Exception e) {
            expanded = "URL malformed: " + e.getMessage();
        }
        return "vars=" + vars + ", expectedVars=[operatorCode, sellerChannel, platformSkuId]"
                + ", urlTemplate=" + getSellerSkusUrl + ", expandedUrl=" + expanded + ", retry=" + retryCount;
    }

    private boolean isUnauthorized(Exception ex) {
        return ex instanceof org.springframework.web.client.HttpStatusCodeException
                && ((org.springframework.web.client.HttpStatusCodeException) ex).getStatusCode().value() == 401;
    }

    private String describe(Exception ex) {
        if (ex instanceof org.springframework.web.client.HttpStatusCodeException) {
            org.springframework.web.client.HttpStatusCodeException h = (org.springframework.web.client.HttpStatusCodeException) ex;
            return "status=" + h.getStatusCode() + ", responseBody=" + h.getResponseBodyAsString();
        }
        Throwable root = ex;
        while (root.getCause() != null) root = root.getCause();
        return "exception=" + ex.getClass().getSimpleName() + ", rootCause=" + root.getClass().getSimpleName() + ": " + ex.getMessage();
    }

    public List<String> getSellerBrandIds(String operatorCode, String platformBrandId) {
        return getSellerBrandIds(operatorCode, platformBrandId, false);
    }

    private List<String> getSellerBrandIds(String operatorCode, String platformBrandId, boolean isRetry) {
        try {
            String cacheKey = operatorCode + "::" + platformBrandId;
            List<String> cachedBrands = brandMap.get(cacheKey);
            if (nonNull(cachedBrands)) {
                loggerService.logInfo("Returning cached brand mapping for " + cachedBrands);
                return cachedBrands;
            }

            String sellerChannel = getSellerChannel(operatorCode);

            if (sellerChannel.equalsIgnoreCase("FALABELLA") &&
                    operatorCode.equalsIgnoreCase("FACO")) {
               return getSellerBrandIdsV2(operatorCode, platformBrandId, cacheKey);
            }

            Map<String, String> uriVariables = new HashMap<>();
            uriVariables.put("operatorCode", operatorCode);
            uriVariables.put("sellerChannel", sellerChannel);
            uriVariables.put("platformBrandId", platformBrandId);
            String token = secretManagerExternalService.getMapperToken(operatorCode.toUpperCase());
            if (!token.isEmpty()) token = token.split("Bearer ")[1];

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(token);
            HttpEntity requestEntity = new HttpEntity<>(headers);

            ResponseEntity<SellerBrandResponse> sellerBrandResponse = restTemplate.exchange(getSellerBrandIdUrl, HttpMethod.GET,
                    requestEntity, SellerBrandResponse.class, uriVariables);
            
            if (sellerBrandResponse.getBody().getSellerBrandId() != null
                    && !sellerBrandResponse.getBody().getSellerBrandId().isEmpty()) {

                List<String> validBrands = new ArrayList<>();
                for (String brandId : sellerBrandResponse.getBody().getSellerBrandId()) {
                    if (StringUtils.hasLength(brandId) && countLetters(brandId) >= 2) {
                        validBrands.add(brandId.toUpperCase());
                    }
                }
                if (!validBrands.isEmpty()) {
                    brandMap.put(cacheKey, validBrands);
                    return validBrands;
                }
            }
        } catch (Exception ex) {
            if (isUnauthorized(ex) && !isRetry) {
                loggerService.logInfo("Token expired (401), refreshing token and retrying getSellerBrandIds...");
                secretManagerExternalService.invalidateToken(operatorCode);
                return getSellerBrandIds(operatorCode, platformBrandId, true);
            }
            loggerService.logWarning("Error in getSellerBrandIds(...) - {}" + ex.getMessage());
        }
        return Collections.singletonList(platformBrandId);
    }

    /**
     * V2: igual que getSellerBrandIds, pero cuando la entrada es FALABELLA + FACO consulta el servicio dos veces
     * y combina los resultados (sin duplicados, en orden):
     *   1) operatorCode=FACL, sellerChannel=FALABELLA
     *   2) operatorCode=SOCO, sellerChannel=SODIMAC
     * Para cualquier otra entrada hace una sola consulta con operatorCode y sellerChannel tal cual.
     */
    public List<String> getSellerBrandIdsV2(String operatorCode, String platformBrandId,String cacheKey ) {
        try {

            String sellerChannel = getSellerChannel(operatorCode);
            Set<String> brandIds = new LinkedHashSet<>();

            if (sellerChannel.equalsIgnoreCase("FALABELLA") && operatorCode.equalsIgnoreCase("FACO")) {
                brandIds.addAll(fetchSellerBrandIds("FACO", "FALABELLA", platformBrandId));
                //brandIds.addAll(fetchSellerBrandIds("FACL", "FALABELLA", platformBrandId));
            }



            List<String> validBrands = new ArrayList<>();
            for (String brandId : brandIds) {
                if (StringUtils.hasLength(brandId) && countLetters(brandId) >= 2 && !brandId.toUpperCase().startsWith("BRAND")) {
                    validBrands.add(brandId.toUpperCase());
                }
            }
            if (!validBrands.isEmpty()) {
                brandMap.put(cacheKey, validBrands);
                return validBrands;
            }
        } catch (Exception ex) {
            loggerService.logWarning("Error in getSellerBrandIdsV2(...) - {}" + ex.getMessage());
        }
        return Collections.singletonList(platformBrandId);
    }

    /**
     * Una consulta al servicio de marcas. Si falla, lo registra y devuelve lista vacía,
     * para que en el caso de dos consultas la otra pueda aportar resultados.
     */
    private List<String> fetchSellerBrandIds(String operatorCode, String sellerChannel, String platformBrandId) {
        return fetchSellerBrandIds(operatorCode, sellerChannel, platformBrandId, false);
    }

    private List<String> fetchSellerBrandIds(String operatorCode, String sellerChannel, String platformBrandId, boolean isRetry) {
        try {
            Map<String, String> uriVariables = new HashMap<>();
            uriVariables.put("operatorCode", operatorCode);
            uriVariables.put("sellerChannel", sellerChannel);
            uriVariables.put("platformBrandId", platformBrandId);
            String token = secretManagerExternalService.getMapperToken(operatorCode.toUpperCase());
            if (!token.isEmpty()) token = token.split("Bearer ")[1];

            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(token);
            HttpEntity<Void> requestEntity = new HttpEntity<>(headers);

            ResponseEntity<SellerBrandResponse> response = restTemplate.exchange(getSellerBrandIdUrl, HttpMethod.GET,
                    requestEntity, SellerBrandResponse.class, uriVariables);
            if (response.getBody() != null && response.getBody().getSellerBrandId() != null) {
                return response.getBody().getSellerBrandId();
            }
        } catch (Exception ex) {
            if (isUnauthorized(ex) && !isRetry) {
                loggerService.logInfo("Token expired (401), refreshing token and retrying fetchSellerBrandIds...");
                secretManagerExternalService.invalidateToken(operatorCode);
                return fetchSellerBrandIds(operatorCode, sellerChannel, platformBrandId, true);
            }
            loggerService.logWarning("Error in fetchSellerBrandIds(" + operatorCode + ", " + sellerChannel + ") - {}" + ex.getMessage());
        }
        return Collections.emptyList();
    }

    private String getSellerChannel(String operatorCode) {
        if (operatorCode.contains("FA") || operatorCode.contains("fa"))
            return "FALABELLA";
        if (operatorCode.contains("SO") || operatorCode.contains("so"))
            return "SODIMAC";
        if (operatorCode.contains("TO") || operatorCode.contains("to"))
            return "TOTTUS";
        return operatorCode;
    }

    /**
     * Counts the number of letters in a string (ignores numbers and other characters)
     */
    private int countLetters(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return (int) text.chars().filter(Character::isLetter).count();
    }

    @Autowired
    public void setRestTemplate(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Autowired
    public void setGetSellerSkusUrl(@Value("${import.get-mapping-seller-skus-url}") String getSellerSkusUrl) {
        this.getSellerSkusUrl = getSellerSkusUrl;
    }

    @Autowired
    public void setGetSellerBrandIdUrl(@Value("${import.get-mapping-seller-brand-url}") String getSellerBrandIdUrl) {
        this.getSellerBrandIdUrl = getSellerBrandIdUrl;
    }
}

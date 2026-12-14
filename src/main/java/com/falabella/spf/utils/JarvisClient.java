package com.falabella.spf.utils;

import com.falabella.spf.model.SPFDiscountListMap;
import com.falabella.spf.model.jarvis.DiscountList;
import com.falabella.spf.model.jarvis.DiscountListMappingResponse;
import com.falabella.spf.model.jarvis.DiscountListOffering;
import com.falabella.spf.model.jarvis.PanguiCodes;
import com.falabella.spf.model.jarvis.UpdatePanguiCodeInDL;
import com.falabella.spf.services.MappingRestClient;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.http.HttpHeaders;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPatch;
import org.apache.http.client.methods.HttpPut;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import static com.falabella.spf.constants.Constants.*;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Component
public class JarvisClient {

    private final static Logger logger = LogManager.getLogger(JarvisClient.class);

    private final String url;
    private final ObjectMapper objectMapper;
    private MappingRestClient mappingRestClient;
    private SecretManagerExternalService secretManagerExternalService;

    private static final String HEADER_REPARSER = "x-cmRef";
    private static final String VALUE_HEADER_REPARSER = "stores-reparser";

    public JarvisClient(@Value("${import.jarvis-url:}") String url) {
        this.url = url;
        objectMapper = new ObjectMapper();
    }

    public void updatePanguiCodes(PanguiCodes panguiCodes, String jarvisPromotionId, String tenant, String seller, String token) {
        updatePanguiCodesWithRetry(panguiCodes, jarvisPromotionId, tenant, seller, token, false);
    }

    private void updatePanguiCodesWithRetry(PanguiCodes panguiCodes, String jarvisPromotionId, String tenant, String seller, String token, boolean isRetry) {
        try {
            String tmpUrl = url.concat(UPDATE_PROMOTION).replace("{promotionId}", jarvisPromotionId)
                    .replace("{tenantId}", tenant);
            HttpPatch request = new HttpPatch(tmpUrl);
            request.setHeader(HttpHeaders.CONTENT_TYPE, "application/json");
            request.setHeader(HttpHeaders.AUTHORIZATION, token);
            request.setHeader(HEADER_REPARSER, VALUE_HEADER_REPARSER);

            request.setEntity(new StringEntity(objectMapper.writeValueAsString(panguiCodes), StandardCharsets.UTF_8));

            logger.info("Request for update pangui codes: {}", request.toString());
            try (CloseableHttpResponse response = HttpClients.custom()
                    .build()
                    .execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());
                logger.info("Response: status={}, body={}", statusCode, responseBody);

                if (statusCode == 401 && !isRetry && secretManagerExternalService != null) {
                    logger.info("Token expired (401), refreshing token and retrying...");
                    secretManagerExternalService.invalidateToken(seller.toUpperCase());
                    logger.info("Obtaining new token...");
                    String newToken = secretManagerExternalService.getCommerceToken(seller.toUpperCase());
                    logger.info("New token obtained, retrying request...");
                    updatePanguiCodesWithRetry(panguiCodes, jarvisPromotionId, tenant, seller, newToken, true);
                } else if (statusCode != 200 && statusCode != 204) {
                    logger.error("Failed to update pangui codes: HTTP status={} body={}", statusCode, responseBody);
                }
            }
        } catch (Exception ex) {
            logger.error("Error in updatePanguiCodes(...)", ex.getMessage());
        }
    }

    public DiscountList getDiscountList(String discountListId, String tenant, String seller, String token) {
        return getDiscountListWithRetry(discountListId, tenant, seller, token, false);
    }

    private DiscountList getDiscountListWithRetry(String discountListId, String tenant, String seller, String token, boolean isRetry) {
        try {
            String tmpUrl = url.concat(GET_DISCOUNT_LIST).replace("{discountListId}", discountListId)
                    .replace("{tenantId}", tenant);
            HttpGet request = new HttpGet(tmpUrl);
            request.setHeader(HttpHeaders.CONTENT_TYPE, "application/json");
            request.setHeader(HttpHeaders.AUTHORIZATION, token);
            request.setHeader(HEADER_REPARSER, VALUE_HEADER_REPARSER);

            logger.info("Request for get discount list: {}", request.toString());
            try (CloseableHttpResponse response = HttpClients.custom()
                    .build()
                    .execute(request)) {

                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());

                logger.info("Response: status={}, body={}", statusCode, responseBody);

                if (statusCode == 200) {
                    ObjectMapper objectMapper = new ObjectMapper();
                    return objectMapper.readValue(responseBody, DiscountList.class);
                } else if (statusCode == 401 && !isRetry && secretManagerExternalService != null) {
                    logger.info("Token expired (401), refreshing token and retrying...");
                    secretManagerExternalService.invalidateToken(seller.toUpperCase());
                    logger.info("Obtaining new token...");
                    String newToken = secretManagerExternalService.getCommerceToken(seller.toUpperCase());
                    logger.info("New token obtained, retrying request...");
                    return getDiscountListWithRetry(discountListId, tenant, seller, newToken, true);
                } else {
                    logger.error("Failed to get discount list: HTTP {}", statusCode);
                    return null;
                }
            }
        } catch (Exception ex) {
            logger.error("Error in gettingDiscoutList(...)" + ex.getMessage());
            return null;
        }
    }

    public void updatePanguiCodeInDl(String discountListId, UpdatePanguiCodeInDL updatePanguiCodeInDL, String tenant, String seller, String token) {
        updatePanguiCodeInDlWithRetry(discountListId, updatePanguiCodeInDL, tenant, seller, token, false);
    }

    private void updatePanguiCodeInDlWithRetry(String discountListId, UpdatePanguiCodeInDL updatePanguiCodeInDL, String tenant, String seller, String token, boolean isRetry) {
        try {
            String tmpUrl = url.concat(GET_DISCOUNT_LIST).replace("{discountListId}", discountListId)
                    .replace("{tenantId}", tenant);
            HttpPut request = new HttpPut(tmpUrl);
            request.setHeader(HttpHeaders.CONTENT_TYPE, "application/json");
            request.setHeader(HttpHeaders.AUTHORIZATION, token);
            request.setHeader(HEADER_REPARSER, VALUE_HEADER_REPARSER);

            request.setEntity(new StringEntity(objectMapper.writeValueAsString(updatePanguiCodeInDL), StandardCharsets.UTF_8));

            logger.info("Request for update pangui code in dl: {}", request.toString());
            try (CloseableHttpResponse response = HttpClients.custom()
                    .build()
                    .execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());
                logger.info("Response: status={}, body={}", statusCode, responseBody);

                if (statusCode == 401 && !isRetry && secretManagerExternalService != null) {
                    logger.info("Token expired (401), refreshing token and retrying...");
                    secretManagerExternalService.invalidateToken(seller.toUpperCase());
                    logger.info("Obtaining new token...");
                    String newToken = secretManagerExternalService.getCommerceToken(seller.toUpperCase());
                    logger.info("New token obtained, retrying request...");
                    updatePanguiCodeInDlWithRetry(discountListId, updatePanguiCodeInDL, tenant, seller, newToken, true);
                } else if (statusCode != 200 && statusCode != 204) {
                    logger.error("Failed to update pangui code in dl: HTTP status={} body={}", statusCode, responseBody);
                }
            }
        } catch (Exception ex) {
            logger.error("Error in updatePanguiCodeInDl(...)", ex.getMessage());
        }
    }

    public List<SPFDiscountListMap> getDiscountListMapping(String discountListId, String panguiCode, String seller, String tenant, String token) {
        return getDiscountListMappingWithRetry(discountListId, panguiCode, seller, tenant, token, false);
    }

    private List<SPFDiscountListMap> getDiscountListMappingWithRetry(String discountListId, String panguiCode, String seller, String tenant, String token, boolean isRetry) {
        try {
            Integer limit = 30, page = 1;
            boolean getMappings = true;
            List<SPFDiscountListMap> dlMappings = new ArrayList<>();
            String currentToken = token;
            int pageRetries = 0;
            final int MAX_PAGE_RETRIES = 20;
            int pagesFetched = 0, jarvisTotalPages = 0, jarvisTotalItems = 0;
            // offeringId -> pages where Jarvis returned it (diagnostics: repeated items taking the place of others)
            java.util.Map<String, List<Integer>> pagesByOffering = new java.util.LinkedHashMap<>();
            // sellerSku -> first offeringId that mapped to it (diagnostics: repeated offering vs shared sellerSku)
            java.util.Map<String, String> offeringBySellerSku = new java.util.HashMap<>();
            int sameOfferingRepeated = 0, sharedSellerSku = 0;

            while(getMappings) {
                String tmpUrl = url.concat(GET_DISCOUND_LIST_MAPPING).replace("{discountListId}", discountListId)
                        .replace("{tenantId}", tenant)
                        .replace("{limit}", limit.toString())
                        .replace("{page}", page.toString());

                HttpGet request = new HttpGet(tmpUrl);
                request.setHeader(HttpHeaders.CONTENT_TYPE, "application/json");
                request.setHeader(HttpHeaders.AUTHORIZATION, currentToken);
                request.setHeader(HEADER_REPARSER, VALUE_HEADER_REPARSER);

                logger.info("Request for get discount list mappings: {}", request.toString());
                try (CloseableHttpResponse response = HttpClients.custom()
                        .build()
                        .execute(request)) {

                    int statusCode = response.getStatusLine().getStatusCode();
                    String responseBody = EntityUtils.toString(response.getEntity());

                    logger.info("Response: status={}, body={}", statusCode, responseBody);

                    if (statusCode == 200) {
                        ObjectMapper objectMapper = new ObjectMapper();
                        DiscountListMappingResponse dlMappingResponse = objectMapper.readValue(responseBody, DiscountListMappingResponse.class);
                        pagesFetched++;
                        jarvisTotalPages = dlMappingResponse.getMeta().getPagination().getTotalPages();
                        jarvisTotalItems = dlMappingResponse.getMeta().getPagination().getTotal();
                        if(dlMappingResponse.getMeta().getPagination().getPage() == dlMappingResponse.getMeta().getPagination().getTotalPages())
                            getMappings = false;
                        // Per-page diagnostic: offeringIds returned by Jarvis and which ones already came in earlier pages
                        StringBuilder pageOfferings = new StringBuilder();
                        StringBuilder pageRepeated = new StringBuilder();
                        java.util.Set<String> seenInThisPage = new java.util.HashSet<>();
                        for (DiscountListOffering item : dlMappingResponse.getData()) {
                            String oid = item.getOfferingId();
                            if (pageOfferings.length() > 0) pageOfferings.append(',');
                            pageOfferings.append(oid);
                            List<Integer> earlierPages = pagesByOffering.get(oid);
                            boolean repeatedInThisPage = !seenInThisPage.add(oid);
                            if (earlierPages != null || repeatedInThisPage) {
                                if (pageRepeated.length() > 0) pageRepeated.append(',');
                                pageRepeated.append(oid).append('(');
                                if (earlierPages != null) {
                                    pageRepeated.append(earlierPages.stream().distinct().map(pg -> "p" + pg).collect(java.util.stream.Collectors.joining(",")));
                                }
                                if (repeatedInThisPage) {
                                    pageRepeated.append(earlierPages != null ? ",same page" : "same page");
                                }
                                pageRepeated.append(')');
                            }
                        }
                        logger.info("DL {} limit={} page={}/{} items={} offerings=[{}] repeatedFromEarlierPages=[{}]",
                                discountListId, limit, page, jarvisTotalPages, dlMappingResponse.getData().size(), pageOfferings, pageRepeated);
                        for (DiscountListOffering item : dlMappingResponse.getData()) {
                            pagesByOffering.computeIfAbsent(item.getOfferingId(), k -> new ArrayList<>()).add(page);
                            String sellerSku = mappingRestClient.getSellerSkus(seller.toUpperCase(), item.getOfferingId(), 0);
                            String firstOffering = offeringBySellerSku.putIfAbsent(sellerSku, item.getOfferingId());
                            if (firstOffering != null) {
                                if (firstOffering.equals(item.getOfferingId())) {
                                    sameOfferingRepeated++;
                                } else {
                                    sharedSellerSku++;
                                    logger.warn("DL {} sellerSku {} shared by offerings {} and {} (page {})", discountListId, sellerSku, firstOffering, item.getOfferingId(), page);
                                }
                            }
                            SPFDiscountListMap spfDLMap = new SPFDiscountListMap(panguiCode, sellerSku, item.getDiscountValue());
                            dlMappings.add(spfDLMap);
                        }
                        page = page + 1;
                        pageRetries = 0;
                    } else if (statusCode == 401 && secretManagerExternalService != null && pageRetries < MAX_PAGE_RETRIES) {
                        pageRetries++;
                        logger.info("Token expired (401), refreshing token and retrying page {} (attempt {}/{})", page, pageRetries, MAX_PAGE_RETRIES);
                        secretManagerExternalService.invalidateToken(seller.toUpperCase());
                        logger.info("Waiting 500ms for token propagation...");
                        Thread.sleep(500);
                        logger.info("Token propagation wait complete, obtaining new token...");
                        currentToken = secretManagerExternalService.getCommerceToken(seller.toUpperCase());
                        logger.info("New token obtained, retrying page {}", page);
                    } else {
                        logger.error("Failed to get discount list mappings: HTTP status={} body={} (retries: {}/{})", statusCode, responseBody, pageRetries, MAX_PAGE_RETRIES);
                        return null;
                    }
                }
             }
             int uniqueOfferings = pagesByOffering.size();
             int repeatedOfferings = 0;
             for (java.util.Map.Entry<String, List<Integer>> e : pagesByOffering.entrySet()) {
                 if (e.getValue().size() > 1) {
                     repeatedOfferings++;
                 }
             }
             logger.info("DL {} pagination summary: pagesFetched={}, jarvisTotalPages={}, jarvisTotalItems={}, skusReturned={}, uniqueOfferings={}, offeringsRepeatedByJarvis={}, extraCopiesFromRepeats={}, missingFromJarvis={}",
                     discountListId, pagesFetched, jarvisTotalPages, jarvisTotalItems, dlMappings.size(), uniqueOfferings,
                     repeatedOfferings, dlMappings.size() - uniqueOfferings, jarvisTotalItems - uniqueOfferings);
             logger.info("DL {} sku mapping summary: itemsReturned={}, uniqueSellerSkus={}, sameOfferingRepeated={}, sellerSkuSharedByDifferentOfferings={}",
                     discountListId, dlMappings.size(), offeringBySellerSku.size(), sameOfferingRepeated, sharedSellerSku);
             return dlMappings;
        } catch (Exception ex) {
            logger.error("Error in gettingDiscoutList(...)" + ex.getMessage());
            return null;
        }
    }

    @Autowired
    public void setMappingRestClient(MappingRestClient mappingRestClient) {
        this.mappingRestClient = mappingRestClient;
    }

    @Autowired
    public void setSecretManagerExternalService(SecretManagerExternalService secretManagerExternalService) {
        this.secretManagerExternalService = secretManagerExternalService;
    }
}

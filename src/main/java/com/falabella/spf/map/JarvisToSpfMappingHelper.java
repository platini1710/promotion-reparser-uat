package com.falabella.spf.map;

import com.falabella.spf.model.jarvis.Promotion;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import com.falabella.spf.constants.Constants;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class JarvisToSpfMappingHelper {

    private final static Logger logger = LogManager.getLogger(JarvisToSpfMappingHelper.class);

    private static List<JarvisToSpfMapping> jarvisToSpfMappingList = new ArrayList<JarvisToSpfMapping>();

    private JarvisAttributeHelper jarvisAttributeHelper;

    public JarvisToSpfMappingHelper() {
        init();
    }

    private void init() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        try {
            InputStream inputStream = JarvisAttributeHelper.class.getClassLoader()
                    .getResourceAsStream("jarvis-spf-map.json");
            jarvisToSpfMappingList = Arrays.asList(objectMapper.readValue(inputStream, JarvisToSpfMapping[].class));
        } catch (IOException e) {
            logger.error(e.getMessage());
        }
    }

    public JarvisToSpfMapping getMappingByJarvisAttributeFullName(String attributeFullName) {
        if (attributeFullName == null || attributeFullName.length() == 0)
            return null;
        for (JarvisToSpfMapping jarvisToSpfMapping : jarvisToSpfMappingList) {
            if (jarvisToSpfMapping.getJarvisAttributeFullName().equals(attributeFullName))
                return jarvisToSpfMapping;
        }
        return null;
    }

    public JarvisToSpfMapping getMappingByJarvisAttributeId(String id, String seller) {
        if (id == null || id.length() == 0)
            return null;
        JarvisAttribute jarvisAttribute = jarvisAttributeHelper.getAttributeById(id, seller);
        if (jarvisAttribute == null)
            return null;

        String attributeFullName = jarvisAttribute.getEntityDomain() + "." + jarvisAttribute.getEntityName() + "."
                + jarvisAttribute.getName();
        return getMappingByJarvisAttributeFullName(attributeFullName);
    }

    public String getSellerKey(Promotion jarvisPromotion) {
        try {
            String sellerId = "";
            if (jarvisPromotion.getSellerId().getValue().getMultiValue() != null && !jarvisPromotion.getSellerId().getValue().getMultiValue().isEmpty())
                sellerId = jarvisPromotion.getSellerId().getValue().getMultiValue().get(0);
            if (!StringUtils.hasLength(sellerId))
                sellerId = jarvisPromotion.getSellerId().getValue().getSingleValue();
            if (StringUtils.hasLength(sellerId))
                return Seller.valueOf(sellerId).key();
        } catch (Exception ex) {
            logger.error(ex);
        }
        return null;
    }

    public boolean ignorePromotion(Promotion jarvisPromotion, String seller, String enableSystemUpdatedEvents) {
        try {
            if (seller == null || seller.isEmpty()) {
                logger.warn("Seller not found, promotion id[{}] ignored", jarvisPromotion.getId());
                return true;
            }
            if (jarvisPromotion.getSellerId().getValue().getSingleValue() != null) {
                if (Seller.valueOf(jarvisPromotion.getSellerId().getValue().getSingleValue()) == null) {
                    logger.warn("Promotion id[{] ignored because sellerId[{}]", jarvisPromotion.getId(),
                            jarvisPromotion.getSellerId().getValue().getSingleValue());
                    return true;
                }
            } else if (jarvisPromotion.getSellerId().getValue().getMultiValue() != null) {
                if (jarvisPromotion.getSellerId().getValue().getMultiValue().size() > 1) {
                    logger.warn("Promotion id[{}] ignored because sellerId have multi values", jarvisPromotion.getId());
                    return true;
                }
                if (Seller.valueOf(jarvisPromotion.getSellerId().getValue().getMultiValue().get(0)) == null) {
                    logger.warn("Promotion id[{}] ignored because sellerId[{}]", jarvisPromotion.getId(),
                            jarvisPromotion.getSellerId().getValue().getMultiValue().get(0));
                    return true;
                }
                if (!Constants.VALID_SELLERS.contains(jarvisPromotion.getSellerId().getValue().getMultiValue().get(0))) {
                    logger.warn("Promotion id[{}] ignored because sellerId[{}]", jarvisPromotion.getId(),
                            jarvisPromotion.getSellerId().getValue().getMultiValue().get(0));
                    return true;
                }
            }

            String channel = jarvisPromotion.getChannel().getValue().getSingleValue();
            if (channel != null && !("SCO".equals(channel) || "POS".equals(channel) || "SCAN_AND_GO".equals(channel)
                    || "MPOS".equals(channel))) {
                logger.warn("promotion id[[]] ignored because channel[{}]", jarvisPromotion.getId(), channel);
                return true;
            } else if (jarvisPromotion.getChannel().getValue().getMultiValue() != null) {
                List<String> channels = jarvisPromotion.getChannel().getValue().getMultiValue();
                if (!(channels.contains("SCO") || channels.contains("POS") || channels.contains("SCAN_AND_GO")
                        || channels.contains("MPOS"))) {
                    logger.warn("Promotion id[{}] ignored because channel{}", jarvisPromotion.getId(), channels);
                    return true;
                }
            }

            if (enableSystemUpdatedEvents.equalsIgnoreCase("false") && jarvisPromotion.getUpdatedBy().equalsIgnoreCase("System")) {
                logger.warn("System updated promotion id[{}] ignored for channel {}", jarvisPromotion.getId(), channel);
                return true;
            }

            if (StringUtils.hasLength(jarvisPromotion.getPanguiCode()) || StringUtils.hasLength(jarvisPromotion.getPanguiCode())) {
                logger.info("Promotion id[{}] to be updated for channel {}", jarvisPromotion.getId(), channel);
            }

            return false;
        } catch (Exception ex) {
            logger.error(ex);
            return true;
        }
    }

    @Autowired
    public void setJarvisAttributeHelper(JarvisAttributeHelper jarvisAttributeHelper) {
        this.jarvisAttributeHelper = jarvisAttributeHelper;
    }
}

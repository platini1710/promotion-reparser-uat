package com.falabella.spf.map;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.io.File;
import java.io.InputStream;
import java.util.*;

@Component
public class JarvisAttributeHelper {

    private static final Logger logger = LoggerFactory.getLogger(JarvisAttributeHelper.class);

    private static final Map<String, List<JarvisAttribute>> jarvisAttributeMapList = new HashMap<>();

    private final String profile;
    private final String attributesDirectory;
    private final Resource[] resources;

    public JarvisAttributeHelper(@Value("${spring.profiles.active:stg}") String profile,
                                 @Value("${import.attributes-directory:}") String attributesDirectory,
                                 @Value("classpath:./jarvis/*-attributes-*.json") Resource[] resources) {
        this.profile = profile;
        this.attributesDirectory = attributesDirectory;
        this.resources = resources;
        init();
    }

    private void init() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        if (StringUtils.hasLength(attributesDirectory)) {
            Collection<File> files = FileUtils.listFiles(new File(attributesDirectory), new String[]{"json"}, false);
            if (!CollectionUtils.isEmpty(files)) {
                for (File file : files) {
                    try {
                        if (file.isFile() && file.getName().contains("-" + profile + ".")) {
                            List<JarvisAttribute> jarvisAttributes = Arrays.asList(objectMapper.readValue(file, JarvisAttribute[].class));
                            jarvisAttributeMapList.put(file.getName().substring(0, 4), jarvisAttributes);
                        }
                    } catch (Exception ex) {
                        logger.error("{} : {}", ex.getMessage(), file.getName());
                    }
                }
            }
        } else if (resources != null) {
            for (Resource resource : resources) {
                try {
                    ClassPathResource cpr = new ClassPathResource("jarvis/" + resource.getFilename());
                    InputStream is = cpr.getInputStream();
                    if (resource.getFilename().contains("-" + profile + ".")) {
                        List<JarvisAttribute> jarvisAttributes = Arrays.asList(objectMapper.readValue(is, JarvisAttribute[].class));
                        jarvisAttributeMapList.put(resource.getFilename().substring(0, 4), jarvisAttributes);
                    }
                } catch (Exception ex) {
                    logger.error("{} : {}", ex.getMessage(), resource.getFilename());
                }
            }
        }
    }

    public JarvisAttribute getAttributeByName(String attributeName, String seller) {
        List<JarvisAttribute> jarvisAttributeList = jarvisAttributeMapList.get(seller);
        if (!CollectionUtils.isEmpty(jarvisAttributeList)) {
            for (JarvisAttribute jarvisAttribute : jarvisAttributeList) {
                if (jarvisAttribute.getName().equals(attributeName))
                    return jarvisAttribute;
            }
        }
        return getAttributeByName(attributeName);
    }

    public JarvisAttribute getAttributeByFullName(String attributeFullName, String seller) {
        List<JarvisAttribute> jarvisAttributeList = jarvisAttributeMapList.get(seller);
        if (!CollectionUtils.isEmpty(jarvisAttributeList)) {
            for (JarvisAttribute jarvisAttribute : jarvisAttributeList) {
                String fullname = jarvisAttribute.getEntityDomain() + "." + jarvisAttribute.getEntityName() + "." + jarvisAttribute.getName();
                if (fullname.equals(attributeFullName))
                    return jarvisAttribute;
            }
        }
        return getAttributeByFullName(attributeFullName);
    }

    public JarvisAttribute getAttributeById(String id, String seller) {
        List<JarvisAttribute> jarvisAttributeList = jarvisAttributeMapList.get(seller);
        if (!CollectionUtils.isEmpty(jarvisAttributeList)) {
            for (JarvisAttribute am : jarvisAttributeList) {
                if (am.getId().equals(id))
                    return am;
            }
        }
        return getAttributeById(id);
    }

    private JarvisAttribute getAttributeByName(String attributeName) {
        if (!StringUtils.hasLength(attributeName))
            return null;
        for (List<JarvisAttribute> jarvisAttributeList : jarvisAttributeMapList.values()) {
            if (!CollectionUtils.isEmpty(jarvisAttributeList)) {
                for (JarvisAttribute jarvisAttribute : jarvisAttributeList) {
                    if (jarvisAttribute.getName().equals(attributeName))
                        return jarvisAttribute;
                }
            }
        }
        return null;
    }

    private JarvisAttribute getAttributeByFullName(String attributeFullName) {
        if (!StringUtils.hasLength(attributeFullName))
            return null;
        for (List<JarvisAttribute> jarvisAttributeList : jarvisAttributeMapList.values()) {
            if (!CollectionUtils.isEmpty(jarvisAttributeList)) {
                for (JarvisAttribute jarvisAttribute : jarvisAttributeList) {
                    String fullname = jarvisAttribute.getEntityDomain() + "." + jarvisAttribute.getEntityName() + "." + jarvisAttribute.getName();
                    if (fullname.equals(attributeFullName))
                        return jarvisAttribute;
                }
            }
        }
        return null;
    }

    private JarvisAttribute getAttributeById(String id) {
        if (!StringUtils.hasLength(id))
            return null;
        for (List<JarvisAttribute> jarvisAttributeList : jarvisAttributeMapList.values()) {
            if (!CollectionUtils.isEmpty(jarvisAttributeList)) {
                for (JarvisAttribute am : jarvisAttributeList) {
                    if (am.getId().equals(id))
                        return am;
                }
            }
        }
        return null;
    }

    public boolean isDiscountValue(String id, String seller) {
        JarvisAttribute jarvisAttribute = getAttributeById(id, seller);
        if (jarvisAttribute != null) {
            return jarvisAttribute.getName().equals("discountValue") && jarvisAttribute.getEntityName().equals("offer") && jarvisAttribute.getEntityDomain().equals("promotion");
        }
        return false;
    }

    public boolean isDiscountListId(String id, String seller) {
        JarvisAttribute jarvisAttribute = getAttributeById(id, seller);
        if (jarvisAttribute != null) {
            return jarvisAttribute.getName().equals("discountListId") && jarvisAttribute.getEntityName().equals("offer") && jarvisAttribute.getEntityDomain().equals("promotion");
        }
        return false;
    }

    public boolean isDiscountType(String id, String seller) {
        JarvisAttribute jarvisAttribute = getAttributeById(id, seller);
        if (jarvisAttribute != null) {
            return jarvisAttribute.getName().equals("discountType") && jarvisAttribute.getEntityName().equals("offer") && jarvisAttribute.getEntityDomain().equals("promotion");
        }
        return false;
    }

    public boolean isItemAttribute(String id, String seller) {
        JarvisAttribute jarvisAttribute = getAttributeById(id, seller);
        if (jarvisAttribute != null) {
            return jarvisAttribute.getName().equals("id") && jarvisAttribute.getEntityName().equals("variant") && jarvisAttribute.getEntityDomain().equals("catalog");
        }
        return false;
    }

    public boolean isCategoryAttribute(String id, String seller) {
        JarvisAttribute jarvisAttribute = getAttributeById(id, seller);
        if (jarvisAttribute != null) {
            return jarvisAttribute.getName().equals("id") && jarvisAttribute.getEntityName().equals("category") && jarvisAttribute.getEntityDomain().equals("catalog");
        }
        return false;
    }

}

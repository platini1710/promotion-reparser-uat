package com.falabella.spf.map;

import com.falabella.spf.JarvisToSpfProcessor;
import com.falabella.spf.dao.ValidacionDAO;
import com.falabella.spf.dao.ValidacionSqlDAO;
import com.falabella.spf.model.SPFAtributo;
import com.falabella.spf.model.SPFValidacion;
import com.falabella.spf.model.SPFValidacionSql;
import org.apache.commons.beanutils.BasicDynaBean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

import static com.falabella.spf.constants.Constants.HIERARCHY_CLAUSE_LIST;
import static com.falabella.spf.constants.Constants.ITEM_CLAUSE_LIST;

@Component
public class SPFMappingHelper {

    private final static Logger logger = LogManager.getLogger(SPFMappingHelper.class);

    @Autowired
    private ValidacionDAO validacionDAO;
    @Autowired
    private ValidacionSqlDAO validacionSqlDAO;

    public boolean isItemClause(String attributeCode) {
        if (attributeCode == null)
            return false;
        return ITEM_CLAUSE_LIST.contains(attributeCode);
    }

    public boolean isHierarchyClause(String attributeCode) {
        if (attributeCode == null)
            return false;
        return HIERARCHY_CLAUSE_LIST.contains(attributeCode);
    }

    public boolean isItemCondition(String conditionCode) {
        if (conditionCode == null)
            return false;

        if ("ParaTodoItem".equals(conditionCode))
            return true;
        if ("SiExisteItem".equals(conditionCode))
            return true;
        if ("MontoMinimo".equals(conditionCode))
            return true;
        if ("PorCada".equals(conditionCode))
            return true;
        return "RangoMontoCant".equals(conditionCode);
    }

    public String getAttributeDataType(String spfAttributeCode, String seller) {
        try {
            List<SPFAtributo> sellerAttributes = JarvisToSpfProcessor.spfAtributosMap.get(seller);
            if (sellerAttributes != null) {
                for (SPFAtributo spfAtributo : sellerAttributes) {
                    if (spfAtributo.getAtrcode().trim().equals(spfAttributeCode))
                        return spfAtributo.getAtrtipdat();
                }
            } else {
                logger.warn("No SPF attributes loaded for seller [{}] when resolving data type for attribute [{}]", seller,
                        spfAttributeCode);
            }

            SPFAtributo fallbackAttribute = findAttributeAcrossSellers(spfAttributeCode, seller);
            if (fallbackAttribute != null) {
                logger.warn("Falling back to SPF attribute [{}] from another seller for seller [{}]", spfAttributeCode, seller);
                return fallbackAttribute.getAtrtipdat();
            }
        } catch (Exception ex) {
            logger.error("on getAttributeDataType(...)", ex);
        }
        return "A"; // alfanumeric
    }

    public SPFAtributo getAttribute(String spfAttributeCode, String seller) {
        try {
            List<SPFAtributo> sellerAttributes = JarvisToSpfProcessor.spfAtributosMap.get(seller);
            if (sellerAttributes != null) {
                for (SPFAtributo spfAtributo : sellerAttributes) {
                    if (spfAtributo.getAtrcode().trim().equals(spfAttributeCode))
                        return spfAtributo;
                }
            } else {
                logger.warn("No SPF attributes loaded for seller [{}] when searching attribute [{}]", seller,
                        spfAttributeCode);
            }

            SPFAtributo fallbackAttribute = findAttributeAcrossSellers(spfAttributeCode, seller);
            if (fallbackAttribute != null) {
                logger.warn("Falling back to SPF attribute [{}] from another seller for seller [{}]", spfAttributeCode, seller);
                return fallbackAttribute;
            }
        } catch (Exception ex) {
            logger.error("on getAttribute(...)", ex);
        }
        return null;
    }

    private SPFAtributo findAttributeAcrossSellers(String spfAttributeCode, String seller) {
        for (String key : JarvisToSpfProcessor.spfAtributosMap.keySet()) {
            if (key.equalsIgnoreCase(seller)) {
                continue;
            }
            List<SPFAtributo> attributes = JarvisToSpfProcessor.spfAtributosMap.get(key);
            if (attributes == null) {
                continue;
            }
            for (SPFAtributo spfAtributo : attributes) {
                if (spfAtributo.getAtrcode().trim().equals(spfAttributeCode)) {
                    return spfAtributo;
                }
            }
        }
        return null;
    }

    public String getDescription(String spfAttributeCode, String attributeValue, String seller) {
        String description = "";
        try {
            SPFAtributo spfAtributo = getAttribute(spfAttributeCode, seller);
            if (spfAtributo != null && spfAtributo.getValcode() != null) {
                SPFValidacion spfValidacion = validacionDAO.findById(spfAtributo.getValcode(), seller);
                if (spfValidacion != null && spfValidacion.getValcode() != null && spfValidacion.getValtipo() != null) {
                    String valcode = spfValidacion.getValcode();
                    if ("S".equals(spfValidacion.getValtipo())) {
                        SPFValidacionSql vals = validacionSqlDAO.findByValcode(valcode, spfValidacion, seller);
                        String baseDatos = vals.getCodidconection();
                        if ("".equals(vals.getCodchkcode())) {
                            return description;
                        }
                        if (!StringUtils.hasLength(baseDatos) || "basica".equalsIgnoreCase(baseDatos))
                            baseDatos = seller + "spf";
                        else
                            baseDatos = seller + "srx";

                        Collection lista = validacionDAO.ejecutaSelectBD(vals.getCodchkcode(), attributeValue, baseDatos);
                        if (lista.size() <= 0) {
                            logger.warn("No data in [{}] for: [{}], [{}], [{}]", baseDatos, spfAttributeCode, attributeValue, seller);
                        } else {
                            Iterator it = lista.iterator();
                            BasicDynaBean bdb = (BasicDynaBean) it.next();
                            String nombdesc = vals.getCodsdesc().toLowerCase();
                            description = (String) bdb.get(nombdesc);
                        }
                    }
                }
            }
        } catch (Exception ex) {
            logger.error("on getDescription(...)", ex);
        }
        return description;
    }

    public String getChildValue(String spfAttributeCode, String attributeValue, String seller) {
        String value = "";
        try {

            SPFAtributo spfAtributo = getAttribute(spfAttributeCode, seller);
            if (spfAtributo != null && spfAtributo.getValcode() != null) {

                SPFValidacion spfValidacion = validacionDAO.findById(spfAtributo.getValcode(), seller);
                if (spfValidacion != null && spfValidacion.getValcode() != null && spfValidacion.getValtipo() != null) {

                    String valcode = spfValidacion.getValcode();
                    if ("S".equals(spfValidacion.getValtipo())) {

                        SPFValidacionSql vals = validacionSqlDAO.findByValcode(valcode, spfValidacion, seller);
                        String baseDatos = vals.getCodidconection();

                        if ("".equals(vals.getCodchkcode())) {
                            return value;
                        }
                        if (!StringUtils.hasLength(baseDatos) || "basica".equalsIgnoreCase(baseDatos))
                            baseDatos = seller + "spf";
                        else
                            baseDatos = seller + "srx";

                        Collection lista = validacionDAO.ejecutaSelectBD(vals.getCodchkcode(), attributeValue, baseDatos);
                        if (lista.size() <= 0) {
                            logger.warn("No data in [{}] for: [{}], [{}], [{}]", baseDatos, spfAttributeCode, attributeValue, seller);
                        } else {
                            Iterator it = lista.iterator();
                            BasicDynaBean bdb = (BasicDynaBean) it.next();

                            Object rawValue = bdb.get("prd_lvl_child");
                            if (rawValue == null) {
                                rawValue = bdb.get("PRD_LVL_CHILD");
                            }

                            if (rawValue != null) {
                                value = String.valueOf(rawValue);
                            }                        }
                    }
                }
            }
        } catch (Exception ex) {
            logger.error("on valueFromSpfValidation(...)", ex);
        }
        return value;
    }
}

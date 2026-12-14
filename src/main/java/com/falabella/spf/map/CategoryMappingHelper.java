package com.falabella.spf.map;

import org.springframework.util.StringUtils;

public class CategoryMappingHelper {

    public static String getSpfCategoryCodeFromJarvisValue(String jarvisCategory, String seller) {
        if ("SOPE".equalsIgnoreCase(seller))
            return getSpfCategoryCodeFromJarvisValueSoPe(jarvisCategory);
        if ("SOCL".equalsIgnoreCase(seller))
            return getSpfCategoryCodeFromJarvisValueSoCl(jarvisCategory);
        if ("FACL".equalsIgnoreCase(seller))
            return getSpfCategoryCodeFromJarvisValueFaCl(jarvisCategory);
        if ("FAPE".equalsIgnoreCase(seller))
            return getSpfCategoryCodeFromJarvisValueFaCl(jarvisCategory);
        if ("FACO".equalsIgnoreCase(seller))
            return getSpfCategoryCodeFromJarvisValueFaCo(jarvisCategory);
        if ("TOPE".equalsIgnoreCase(seller))
            return getSpfCategoryCodeFromJarvisValueToPe(jarvisCategory);
        return null;
    }

    public static String getSpfCategoryCodeFromJarvisValueSoCl(String jarvisCategory) {
        if (jarvisCategory != null) {
            if (jarvisCategory.length() == 2)
                return "depto";
            if (jarvisCategory.length() == 4)
                return "familia";
            if (jarvisCategory.length() == 6)
                return "subfam";
            if (jarvisCategory.length() == 8)
                return "grupo";
            if (jarvisCategory.length() == 10)
                return "conjunto";
        }
        return null;
    }

    public static String getSpfCategoryCodeFromJarvisValueFaCl(String jarvisCategory) {
        if (jarvisCategory != null) {
            if (jarvisCategory.length() == 3) {
                return "linea";
            }
            if (jarvisCategory.length() == 5)
                return "slinea";
            if (jarvisCategory.length() == 7)
                return "clase";
            if (jarvisCategory.length() == 9)
                return "sclase";
            if (jarvisCategory.length() == 11)
                return "sclase";
        }
        return null;
    }

    public static String getSpfCategoryCodeFromJarvisValueSoPe(String jarvisCategory) {
        return getSpfCategoryCodeFromJarvisValueSoCl(jarvisCategory);
    }

    public static String getSpfCategoryCodeFromJarvisValueFaCo(String jarvisCategory) {
        return getSpfCategoryCodeFromJarvisValueFaCl(jarvisCategory);
    }

    public static String getSpfCategoryCodeFromJarvisValueToPe(String jarvisCategory) {
        if (jarvisCategory != null) {
            if (jarvisCategory.length() == 3) return "division";
            if (jarvisCategory.length() == 5) return "depto";
            if (jarvisCategory.length() == 7) return "sdepto";
            if (jarvisCategory.length() == 9) return "clase";
            if (jarvisCategory.length() == 11) return "sclase";
        }
        return null;
    }

    public static boolean isCategoryAttribute(String attributeCode) {
        if (!StringUtils.hasLength(attributeCode))
            return false;

        if ("depto".equals(attributeCode))
            return true;
        if ("division".equals(attributeCode))
            return true;
        if ("sdepto".equals(attributeCode))
            return true;
        if ("depto".equals(attributeCode))
            return true;
        if ("sclase".equals(attributeCode))
            return true;
        if ("clase".equals(attributeCode))
            return true;
        if ("slinea".equals(attributeCode))
            return true;
        if ("linea".equals(attributeCode))
            return true;
        if ("subfam".equals(attributeCode))
            return true;
        if ("familia".equals(attributeCode))
            return true;
        if ("grupo".equals(attributeCode))
            return true;
        if ("conjunto".equals(attributeCode))
            return true;
        return "linea".equals(attributeCode);

    }
}

package com.falabella.spf.map;

import java.util.List;

public class JarvisToSpfMapping {

    private String jarvisAttributeFullName;
    private String spfConditionCode;
    private String spfAttributeCode;
    private List<ValueMapping> valueMapping;

    public String getJarvisAttributeFullName() {
        return jarvisAttributeFullName;
    }

    public void setJarvisAttributeFullName(String jarvisAttributeFullName) {
        this.jarvisAttributeFullName = jarvisAttributeFullName;
    }

    public String getSpfConditionCode() {
        return spfConditionCode;
    }

    public void setSpfConditionCode(String spfConditionCode) {
        this.spfConditionCode = spfConditionCode;
    }

    public List<ValueMapping> getValueMapping() {
        return valueMapping;
    }

    public void setValueMapping(List<ValueMapping> valueMapping) {
        this.valueMapping = valueMapping;
    }

    public String getSpfAttributeCode() {
        return spfAttributeCode;
    }

    public void setSpfAttributeCode(String spfAttribute) {
        this.spfAttributeCode = spfAttribute;
    }
}

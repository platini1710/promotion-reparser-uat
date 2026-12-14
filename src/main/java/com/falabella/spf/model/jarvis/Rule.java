package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Rule {

    @JsonProperty("operator")
    protected String operator = null;

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
    }
}

package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class MultiRule extends Rule {

    @JsonProperty("rules")
    private List<SingleRule> rules = null;

    public void setRules(List<SingleRule> rules) {
        this.rules = rules;
    }

    public List<SingleRule> getRules() {
        return rules;
    }

}

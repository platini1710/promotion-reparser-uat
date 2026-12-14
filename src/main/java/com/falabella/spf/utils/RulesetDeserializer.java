package com.falabella.spf.utils;

import com.falabella.spf.model.jarvis.*;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class RulesetDeserializer extends StdDeserializer<Ruleset> {

    public RulesetDeserializer() {
        this(null);
    }

    public RulesetDeserializer(Class<?> vc) {
        super(vc);
    }

    @Override
    public Ruleset deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Ruleset ruleset = new Ruleset();
        JsonNode node = jsonParser.getCodec().readTree(jsonParser);
        if (node != null) {
            if (node.get("operator") != null)
                ruleset.setOperator(node.get("operator").asText());
            ArrayNode ruleArray = (ArrayNode) node.get("rules");
            if (ruleArray != null) {
                List<Rule> rules = new ArrayList<Rule>();
                ruleset.setRules(rules);
                for (JsonNode ruleNode : ruleArray) {
                    ArrayNode ruleArrayInner = (ArrayNode) ruleNode.get("rules");
                    if (ruleArrayInner != null && ruleArrayInner.size() > 0) {
                        rules.add(getMultiRule(ruleNode));
                    } else {
                        rules.add(getSingleRule(ruleNode));
                    }
                }
            }
        }
        return ruleset;
    }

    private MultiRule getMultiRule(JsonNode ruleNode) {
        List<SingleRule> singleRules = new ArrayList<SingleRule>();
        String operator = ruleNode.get("operator").asText();
        MultiRule multiRule = new MultiRule();
        multiRule.setRules(singleRules);
        multiRule.setOperator(operator);
        ArrayNode ruleArray = (ArrayNode) ruleNode.get("rules");
        for (JsonNode node : ruleArray) {
            ArrayNode ruleArrayInner = (ArrayNode) node.get("rules");
            if (ruleArrayInner != null && ruleArrayInner.size() > 0) {
                getMultiRule(node);
            } else {
                singleRules.add(getSingleRule(node));
            }
        }
        return multiRule;
    }

    private SingleRule getSingleRule(JsonNode ruleNode) {
        String operator = ruleNode.get("operator").asText();
        String key = ruleNode.get("key").asText();
        JsonNode valueNode = ruleNode.get("value");
        SingleRule singleRule = new SingleRule();
        singleRule.setKey(key);
        singleRule.setOperator(operator);
        singleRule.setValue(getValue(valueNode));
        return singleRule;
    }

    private Value getValue(JsonNode valueNode) {
        Value value = new Value();
        if (valueNode.get("singleValue") != null)
            value.setSingleValue(valueNode.get("singleValue").asText());

        ArrayNode multiValueArray = (ArrayNode) valueNode.get("multiValue");
        if (multiValueArray != null && multiValueArray.size() > 0) {
            List<String> multiValue = new ArrayList<String>();
            for (JsonNode val : multiValueArray)
                multiValue.add(val.asText());
            value.setMultiValue(multiValue);
        }
        return value;
    }
}

package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * ConditionsExclusions
 */
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class RuleSetImpl {
    @JsonProperty("operator")
    private String operator = null;

    @JsonProperty("rules")
    private List<Rule> rules = null;

    public RuleSetImpl operator(String operator) {
        this.operator = operator;
        return this;
    }

    /**
     * Applicable operators for rules AND,OR
     *
     * @return operator
     **/
    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public RuleSetImpl rules(List<Rule> rules) {
        this.rules = rules;
        return this;
    }

    public RuleSetImpl addRulesItem(Rule ruleItem) {
        if (this.rules == null) {
            this.rules = new ArrayList<Rule>();
        }
        this.rules.add(ruleItem);
        return this;
    }

    /**
     * reglas
     *
     * @return rules
     **/
    public List<Rule> getRules() {
        return rules;
    }

    public void setRules(List<Rule> rules) {
        this.rules = rules;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RuleSetImpl ruleSetImpl = (RuleSetImpl) o;
//    return Objects.equals(this.operator, conditionsExclusions.operator) &&
//        Objects.equals(this.rules, conditionsExclusions.rules);

        return this.operator.equals(ruleSetImpl.operator) && this.rules.equals(ruleSetImpl.rules);
    }

    @Override
    public int hashCode() {
        return Arrays.asList(this.operator, this.rules).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ConditionsExclusions {\n");

        sb.append("    operator: ").append(toIndentedString(operator)).append("\n");
        sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces
     * (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}

package com.falabella.spf.model.jarvis;

import com.falabella.spf.utils.RulesetDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * arreglo de reglas
 */
//@Schema(description = "arreglo de reglas")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")

@JsonDeserialize(using = RulesetDeserializer.class)
public class Ruleset {
    @JsonProperty("operator")
    protected String operator = null;

    @JsonProperty("rules")
    protected List<Rule> rules = null;

    public Ruleset operator(String operator) {
        this.operator = operator;
        return this;
    }

    /**
     * Applicable operators for rules AND,OR
     *
     * @return operator
     **/
//  @Schema(example = "OR", description = "Applicable operators for rules AND,OR")
    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public Ruleset rules(List<Rule> ruleValues) {
        this.rules = ruleValues;
        return this;
    }

    public Ruleset addRulesItem(Rule rulesItem) {
        if (this.rules == null) {
            this.rules = new ArrayList<Rule>();
        }
        this.rules.add(rulesItem);
        return this;
    }

    /**
     * reglas
     *
     * @return rules
     **/
//  @Schema(description = "reglas")
//      @Valid
    public List<Rule> getRules() {
        return rules;
    }

    public void setRules(List<Rule> ruleValues) {
        this.rules = ruleValues;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Ruleset ruleset = (Ruleset) o;
//    return Objects.equals(this.operator, ruleset.operator) &&
//        Objects.equals(this.rules, ruleset.rules);

        return this.operator.equals(ruleset.operator) &&
                this.rules.equals(ruleset.rules);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(operator, rules);
        return Arrays.asList(operator, rules).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Ruleset {\n");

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

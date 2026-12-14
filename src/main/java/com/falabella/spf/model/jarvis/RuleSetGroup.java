package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * grupo de reglas, usando en condiciones
 */
//@Schema(description = "grupo de reglas, usando en condiciones")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class RuleSetGroup extends Ruleset {

    @JsonProperty("groupId")
    private String groupId = null;

    public RuleSetGroup operator(String operator) {
        super.operator = operator;
        return this;
    }

    /**
     * operador
     *
     * @return operator
     **/
//  @Schema(example = "AND", description = "operador")
    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public RuleSetGroup groupId(String groupId) {
        this.groupId = groupId;
        return this;
    }

    /**
     * id grupo
     *
     * @return groupId
     **/
//  @Schema(example = "e614b85b-a86c-5a00-86bd-a41d98d15bf8", description = "id grupo")
    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RuleSetGroup ruleSetGroup = (RuleSetGroup) o;
//    return Objects.equals(this.operator, ruleSetGroup.operator) &&
//        Objects.equals(this.rules, ruleSetGroup.rules) &&
//        Objects.equals(this.groupId, ruleSetGroup.groupId);
        return this.operator.equals(ruleSetGroup.operator) &&
                this.rules.equals(ruleSetGroup.rules) &&
                this.groupId.equals(ruleSetGroup.groupId);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(operator, rules, groupId);
        return Arrays.asList(operator, rules, groupId).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RuleSetGroup {\n");

        sb.append("    operator: ").append(toIndentedString(operator)).append("\n");
        sb.append("    rules: ").append(toIndentedString(rules)).append("\n");
        sb.append("    groupId: ").append(toIndentedString(groupId)).append("\n");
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

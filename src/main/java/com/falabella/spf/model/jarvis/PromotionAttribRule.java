package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * PromotionChannel
 */
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class PromotionAttribRule {
    @JsonProperty("key")
    private String key = null;

    @JsonProperty("operator")
    private String operator = null;

    @JsonProperty("value")
    private Value value = null;

    public PromotionAttribRule key(String key) {
        this.key = key;
        return this;
    }

    /**
     * Attribute key on which promotion will apply
     *
     * @return key
     **/
//  @Schema(example = "6589b91c-7a1a-52e1-840b-171acdc5a0c7", description = "Attribute key on which promotion will apply")
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public PromotionAttribRule operator(String operator) {
        this.operator = operator;
        return this;
    }

    /**
     * Operator that will apply on attribute
     *
     * @return operator
     **/
//  @Schema(example = "isEqualTo", description = "Operator that will apply on attribute")
    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public PromotionAttribRule value(Value value) {
        this.value = value;
        return this;
    }

    /**
     * Get value
     *
     * @return value
     **/
//  @Schema(description = "")
//
//    @Valid
    public Value getValue() {
        return value;
    }

    public void setValue(Value value) {
        this.value = value;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PromotionAttribRule promotionAttribRule = (PromotionAttribRule) o;
//    return Objects.equals(this.key, promotionAttribRule.key) &&
//        Objects.equals(this.operator, promotionAttribRule.operator) &&
//        Objects.equals(this.value, promotionAttribRule.value);

        return this.key.equals(promotionAttribRule.key) &&
                this.operator.equals(promotionAttribRule.operator) &&
                this.value.equals(promotionAttribRule.value);
    }

    @Override
    public int hashCode() {
        return Arrays.asList(key, operator, value).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PromotionChannel {\n");

        sb.append("    key: ").append(toIndentedString(key)).append("\n");
        sb.append("    operator: ").append(toIndentedString(operator)).append("\n");
        sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

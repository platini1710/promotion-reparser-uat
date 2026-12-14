package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

public class SingleRule extends Rule {

    @JsonProperty("key")
    private String key = null;

    @JsonProperty("value")
    private Value value = null;

    public SingleRule key(String key) {
        this.key = key;
        return this;
    }


    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public SingleRule operator(String operator) {
        this.operator = operator;
        return this;
    }

    public SingleRule value(Value value) {
        this.value = value;
        return this;
    }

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
        SingleRule singleRule = (SingleRule) o;
        return this.key.equals(singleRule.key) &&
                this.operator.equals(singleRule.operator) &&
                this.value.equals(singleRule.value);
    }

    @Override
    public int hashCode() {
        return Arrays.asList(key, operator, value).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RuleValue {\n");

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

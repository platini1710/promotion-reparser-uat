package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * valor unitario o multivalue (solo uno de ellos), usado en reglas
 */
//@Schema(description = "valor unitario o multivalue (solo uno de ellos), usado en reglas")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Value {
    @JsonProperty("singleValue")
    private String singleValue = null;

    @JsonProperty("multiValue")
//  @Valid
    private List<String> multiValue = null;

    public Value singleValue(String singleValue) {
        this.singleValue = singleValue;
        return this;
    }

    /**
     * Attribute value on which promotion will apply
     *
     * @return singleValue
     **/
//  @Schema(example = "Nike", description = "Attribute value on which promotion will apply")
    public String getSingleValue() {
        return singleValue;
    }

    public void setSingleValue(String singleValue) {
        this.singleValue = singleValue;
    }

    public Value multiValue(List<String> multiValue) {
        this.multiValue = multiValue;
        return this;
    }

    public Value addMultiValueItem(String multiValueItem) {
        if (this.multiValue == null) {
            this.multiValue = new ArrayList<String>();
        }
        this.multiValue.add(multiValueItem);
        return this;
    }

    /**
     * Attribute values on which promotion will apply
     *
     * @return multiValue
     **/
//  @Schema(example = "[\"Nike\"]", description = "Attribute values on which promotion will apply")
    public List<String> getMultiValue() {
        return multiValue;
    }

    public void setMultiValue(List<String> multiValue) {
        this.multiValue = multiValue;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Value value = (Value) o;
//    return Objects.equals(this.singleValue, value.singleValue) &&
//        Objects.equals(this.multiValue, value.multiValue);
        return this.singleValue.equals(value.singleValue) &&
                this.multiValue.equals(value.multiValue);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(singleValue, multiValue);
        return Arrays.asList(singleValue, multiValue).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Value {\n");

        sb.append("    singleValue: ").append(toIndentedString(singleValue)).append("\n");
        sb.append("    multiValue: ").append(toIndentedString(multiValue)).append("\n");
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

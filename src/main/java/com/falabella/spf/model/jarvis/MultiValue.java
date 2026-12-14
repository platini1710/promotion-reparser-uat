package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * valor multivalue , usado en atributos promocion del tipo regla
 */
//@Schema(description = "valor multivalue , usado en atributos promocion del tipo regla")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class MultiValue {
    @JsonProperty("multiValue")
//  @Valid
    private List<String> multiValue = null;

    public MultiValue multiValue(List<String> multiValue) {
        this.multiValue = multiValue;
        return this;
    }

    public MultiValue addMultiValueItem(String multiValueItem) {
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
//  @Schema(description = "Attribute values on which promotion will apply")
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
        MultiValue multiValue = (MultiValue) o;
//    return Objects.equals(this.multiValue, multiValue.multiValue);
        return this.multiValue.equals(multiValue.multiValue);
    }

    @Override
    public int hashCode() {
        return Arrays.asList(multiValue).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MultiValue {\n");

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

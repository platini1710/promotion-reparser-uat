package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * definicion prorrateo
 */
//@Schema(description = "definicion prorrateo")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Proration {
    @JsonProperty("value")
    private String value = null;

    public Proration value(String value) {
        this.value = value;
        return this;
    }

    /**
     * tipo
     *
     * @return value
     **/
//  @Schema(example = "Prorate over condition items", description = "tipo")
    public String getValue() {
        return value;
    }

    public void setValue(String value) {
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
        Proration proration = (Proration) o;
//    return Objects.equals(this.value, proration.value);
        return this.value.equals(proration.value);
    }

    @Override
    public int hashCode() {
        return Arrays.asList(value).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Proration {\n");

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

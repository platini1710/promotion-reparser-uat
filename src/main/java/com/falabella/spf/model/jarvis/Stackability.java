package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.math.BigDecimal;
import java.util.Arrays;

/**
 * Stackability
 */
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class Stackability {
    @JsonProperty("bestDiscount")
    private Boolean bestDiscount = true;

    @JsonProperty("priority")
    private BigDecimal priority = null;

    @JsonProperty("type")
    private String type = "Stackable";

    public Stackability bestDiscount(Boolean bestDiscount) {
        this.bestDiscount = bestDiscount;
        return this;
    }

    /**
     * promotion application order
     *
     * @return bestDiscount
     **/
//  @Schema(description = "promotion application order")
    public Boolean isBestDiscount() {
        return bestDiscount;
    }

    public void setBestDiscount(Boolean bestDiscount) {
        this.bestDiscount = bestDiscount;
    }

    public Stackability priority(BigDecimal priority) {
        this.priority = priority;
        return this;
    }

    /**
     * priority
     *
     * @return priority
     **/
//  @Schema(example = "2.09", description = "priority")
//
//    @Valid
    public BigDecimal getPriority() {
        return priority;
    }

    public void setPriority(BigDecimal priority) {
        this.priority = priority;
    }

    public Stackability type(String type) {
        this.type = type;
        return this;
    }

    /**
     * Stackability type, values - Non Stackable,Stackable,Final Discount
     *
     * @return type
     **/
//  @Schema(description = "Stackability type, values - Non Stackable,Stackable,Final Discount")
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Stackability stackability = (Stackability) o;
//    return Objects.equals(this.bestDiscount, stackability.bestDiscount) &&
//        Objects.equals(this.priority, stackability.priority) &&
//        Objects.equals(this.type, stackability.type);
        return this.bestDiscount.equals(stackability.bestDiscount) &&
                this.priority.equals(stackability.priority) &&
                this.type.equals(stackability.type);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(bestDiscount, priority, type);
        return Arrays.asList(bestDiscount, priority, type).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class Stackability {\n");

        sb.append("    bestDiscount: ").append(toIndentedString(bestDiscount)).append("\n");
        sb.append("    priority: ").append(toIndentedString(priority)).append("\n");
        sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Arrays;

/**
 * Limits that will apply on the promotion
 */
//@Schema(description = "Limits that will apply on the promotion")
//@Validated
//@javax.annotation.Generated(value = "io.swagger.codegen.v3.generators.java.SpringCodegen", date = "2023-02-12T20:39:28.882Z[GMT]")


public class RedemptionLimits {
    @JsonProperty("usageLimit")
    private Integer usageLimit = 0;

    @JsonProperty("usageLimitPerUser")
    private Integer usageLimitPerUser = 0;

    @JsonProperty("usageLimitPerOrder")
    private Integer usageLimitPerOrder = 0;

    public RedemptionLimits usageLimit(Integer usageLimit) {
        this.usageLimit = usageLimit;
        return this;
    }

    /**
     * Limit for overall usage
     *
     * @return usageLimit
     **/
//  @Schema(example = "10", description = "Limit for overall usage")
    public Integer getUsageLimit() {
        return usageLimit;
    }

    public void setUsageLimit(Integer usageLimit) {
        this.usageLimit = usageLimit;
    }

    public RedemptionLimits usageLimitPerUser(Integer usageLimitPerUser) {
        this.usageLimitPerUser = usageLimitPerUser;
        return this;
    }

    /**
     * Limit for usage per user
     *
     * @return usageLimitPerUser
     **/
//  @Schema(example = "10", description = "Limit for usage per user")
    public Integer getUsageLimitPerUser() {
        return usageLimitPerUser;
    }

    public void setUsageLimitPerUser(Integer usageLimitPerUser) {
        this.usageLimitPerUser = usageLimitPerUser;
    }

    public RedemptionLimits usageLimitPerOrder(Integer usageLimitPerOrder) {
        this.usageLimitPerOrder = usageLimitPerOrder;
        return this;
    }

    /**
     * Limit for usage per order
     *
     * @return usageLimitPerOrder
     **/
//  @Schema(example = "10", description = "Limit for usage per order")
    public Integer getUsageLimitPerOrder() {
        return usageLimitPerOrder;
    }

    public void setUsageLimitPerOrder(Integer usageLimitPerOrder) {
        this.usageLimitPerOrder = usageLimitPerOrder;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RedemptionLimits redemptionLimits = (RedemptionLimits) o;
//    return Objects.equals(this.usageLimit, redemptionLimits.usageLimit) &&
//        Objects.equals(this.usageLimitPerUser, redemptionLimits.usageLimitPerUser) &&
//        Objects.equals(this.usageLimitPerOrder, redemptionLimits.usageLimitPerOrder);

        return this.usageLimit.equals(redemptionLimits.usageLimit) &&
                this.usageLimitPerUser.equals(redemptionLimits.usageLimitPerUser) &&
                this.usageLimitPerOrder.equals(redemptionLimits.usageLimitPerOrder);
    }

    @Override
    public int hashCode() {
//    return Objects.hash(usageLimit, usageLimitPerUser, usageLimitPerOrder);
        return Arrays.asList(usageLimit, usageLimitPerUser, usageLimitPerOrder).hashCode();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RedemptionLimits {\n");

        sb.append("    usageLimit: ").append(toIndentedString(usageLimit)).append("\n");
        sb.append("    usageLimitPerUser: ").append(toIndentedString(usageLimitPerUser)).append("\n");
        sb.append("    usageLimitPerOrder: ").append(toIndentedString(usageLimitPerOrder)).append("\n");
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

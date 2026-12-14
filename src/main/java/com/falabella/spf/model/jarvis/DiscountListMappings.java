package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class DiscountListMappings {

    @JsonProperty("discounts")
    private List<DiscountListOffering> discounts;

    public List<DiscountListOffering> getDiscounts() {
        return discounts;
    }

    public void setDiscounts(List<DiscountListOffering> discounts) {
        this.discounts = discounts;
    }

}

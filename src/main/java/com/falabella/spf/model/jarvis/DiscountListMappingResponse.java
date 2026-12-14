package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class DiscountListMappingResponse {

    @JsonProperty("data")
    private List<DiscountListOffering> data;

    @JsonProperty("meta")
    private Meta meta;

    public List<DiscountListOffering> getData() {
        return data;
    }

    public void setData(List<DiscountListOffering> data) {
        this.data = data;
    }

    public Meta getMeta() {
        return meta;
    }

    public void setMeta(Meta meta) {
        this.meta = meta;
    }
}

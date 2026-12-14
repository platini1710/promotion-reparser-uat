package com.falabella.spf.model.jarvis;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DlMappingEvent {
    @JsonProperty("stores")
    private final SingleRule stores = null;

    @JsonProperty("channel")
    private final SingleRule channel = null;

    @JsonProperty("data")
    public List<DiscountListOffering> data;
}

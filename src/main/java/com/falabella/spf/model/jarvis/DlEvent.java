package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DlEvent {
    @JsonProperty("stores")
    private final SingleRule stores = null;

    @JsonProperty("channel")
    private final SingleRule channel = null;

    @JsonProperty("data")
    public DiscountList data;
}

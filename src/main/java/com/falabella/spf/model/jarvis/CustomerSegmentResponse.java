package com.falabella.spf.model.jarvis;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CustomerSegmentResponse {

    private String segmentId;

    @JsonAlias({"customers", "ruts", "rutList", "identificationNumbers"})
    private List<String> ruts = new ArrayList<>();

    private int totalRecords;

    public CustomerSegmentResponse() {
    }

    public CustomerSegmentResponse(String segmentId, List<String> ruts) {
        this.segmentId = segmentId;
        this.ruts = ruts;
        this.totalRecords = ruts != null ? ruts.size() : 0;
    }

    public String getSegmentId() {
        return segmentId;
    }

    public void setSegmentId(String segmentId) {
        this.segmentId = segmentId;
    }

    public List<String> getRuts() {
        return ruts;
    }

    public void setRuts(List<String> ruts) {
        this.ruts = ruts;
    }

    public int getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }
}

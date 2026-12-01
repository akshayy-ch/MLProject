package com.hack.sih26104.dto;

import lombok.Data;

import java.util.Map;

@Data
public class M2Response {

    private Double speakerSimilarity;

    private Boolean speakerMatch;

    private String transcript;

    private Map<String, Object> fraudSignals;
}
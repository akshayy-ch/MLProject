package com.hack.sih26104.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnalyzeResponse {

    private int riskScore;

    private String riskLevel;

    private double deepfakeProbability;

    private double speakerSimilarity;

    private List<String> fraudIndicators;

    private String recommendation;
}
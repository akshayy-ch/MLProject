package com.hack.sih26104.dto;

import lombok.Data;

@Data
public class AnalyzeRequest {

    // M1
    private double deepfakeProbability;

    // M2
    private double speakerSimilarity;
    private boolean speakerMatch;

    private String transcript;

    private boolean moneyRequest;
    private boolean urgency;
    private boolean otpRequest;
    private boolean secrecy;
    private boolean impersonation;
    private boolean authorityClaim;
}
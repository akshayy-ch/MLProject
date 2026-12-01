package com.hack.sih26104.dto;

import lombok.Data;

@Data
public class FraudSignals {
    private boolean moneyRequest;
    private String urgency;
    private boolean otpRequest;
    private boolean secrecy;
    private boolean impersonation;
    private boolean authorityClaim;
}

package com.hack.sih26104.service;

import com.hack.sih26104.dto.AnalyzeRequest;
import com.hack.sih26104.dto.AnalyzeResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RiskService {

    public AnalyzeResponse analyze(AnalyzeRequest request) {

        double deepfakeProbability = request.getDeepfakeProbability();
        double speakerSimilarity = request.getSpeakerSimilarity();

        // -----------------------------
        // 1. Calculate base risk
        // -----------------------------

        double deepfakeRisk = deepfakeProbability * 60;

        double speakerRisk = (1 - speakerSimilarity) * 25;

        double fraudRisk = calculateFraudRisk(request);

        double totalRisk = deepfakeRisk + speakerRisk + fraudRisk;

        // Keep score between 0 and 100
        int riskScore = (int) Math.round(
                Math.min(100, Math.max(0, totalRisk))
        );

        // -----------------------------
        // 2. Determine risk level
        // -----------------------------

        String riskLevel;

        if (riskScore >= 70) {
            riskLevel = "HIGH";
        } else if (riskScore >= 40) {
            riskLevel = "MEDIUM";
        } else {
            riskLevel = "LOW";
        }

        // -----------------------------
        // 3. Collect fraud indicators
        // -----------------------------

        List<String> fraudIndicators = getFraudIndicators(request);

        // -----------------------------
        // 4. Recommendation
        // -----------------------------

        String recommendation;

        if (riskScore >= 70) {
            recommendation = "VERIFY_CALLER";
        } else if (riskScore >= 40) {
            recommendation = "USE_MFA";
        } else {
            recommendation = "ALLOW";
        }

        // -----------------------------
        // 5. Build response
        // -----------------------------

        AnalyzeResponse response = new AnalyzeResponse();

        response.setRiskScore(riskScore);
        response.setRiskLevel(riskLevel);
        response.setDeepfakeProbability(deepfakeProbability);
        response.setSpeakerSimilarity(speakerSimilarity);
        response.setFraudIndicators(fraudIndicators);
        response.setRecommendation(recommendation);

        return response;
    }

    private double calculateFraudRisk(AnalyzeRequest request) {

        double risk = 0;

        if (request.isMoneyRequest()) {
            risk += 5;
        }

        if (request.isUrgency()) {
            risk += 3;
        }

        if (request.isOtpRequest()) {
            risk += 5;
        }

        if (request.isSecrecy()) {
            risk += 3;
        }

        if (request.isImpersonation()) {
            risk += 5;
        }

        if (request.isAuthorityClaim()) {
            risk += 3;
        }

        return risk;
    }

    private List<String> getFraudIndicators(AnalyzeRequest request) {

        List<String> indicators = new ArrayList<>();

        if (request.isMoneyRequest()) {
            indicators.add("money_request");
        }

        if (request.isUrgency()) {
            indicators.add("urgent_request");
        }

        if (request.isOtpRequest()) {
            indicators.add("otp_request");
        }

        if (request.isSecrecy()) {
            indicators.add("secrecy");
        }

        if (request.isImpersonation()) {
            indicators.add("impersonation");
        }

        if (request.isAuthorityClaim()) {
            indicators.add("authority_claim");
        }

        return indicators;
    }
}
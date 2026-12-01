package com.hack.sih26104.controller;

import com.hack.sih26104.dto.AnalyzeRequest;
import com.hack.sih26104.dto.AnalyzeResponse;
import com.hack.sih26104.dto.M1Response;
import com.hack.sih26104.dto.M2Response;
import com.hack.sih26104.service.M1Client;
import com.hack.sih26104.service.M2Client;
import com.hack.sih26104.service.RiskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
public class AnalyzeController {

    private final M1Client m1Client;
    private final M2Client m2Client;
    private final RiskService riskService;

    public AnalyzeController(
            M1Client m1Client,
            M2Client m2Client,
            RiskService riskService
    ) {
        this.m1Client = m1Client;
        this.m2Client = m2Client;
        this.riskService = riskService;
    }

    @PostMapping(
            value = "/analyze",
            consumes = "multipart/form-data"
    )
    public ResponseEntity<AnalyzeResponse> analyze(
            @RequestParam("audio") MultipartFile audio
    ) throws Exception {

        M1Response m1Response =
                m1Client.detect(audio);

        M2Response m2Response =
                m2Client.analyze(audio);

        AnalyzeRequest request =
                new AnalyzeRequest();

        request.setDeepfakeProbability(
                m1Response.getDeepfakeProbability()
        );

        request.setSpeakerSimilarity(
                m2Response.getSpeakerSimilarity()
        );

        request.setSpeakerMatch(
                m2Response.getSpeakerMatch()
        );

        request.setTranscript(
                m2Response.getTranscript()
        );

        return ResponseEntity.ok(
                riskService.analyze(request)
        );
    }
}
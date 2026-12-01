package com.hack.sih26104.controller;

import com.hack.sih26104.dto.M2Response;
import com.hack.sih26104.service.M2Client;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/test")
public class M2TestController {

    private final M2Client m2Client;

    public M2TestController(M2Client m2Client) {
        this.m2Client = m2Client;
    }

    @PostMapping(value = "/m2", consumes = "multipart/form-data")
    public ResponseEntity<M2Response> testM2(@RequestParam("reference_audio") MultipartFile referenceAudio,
            @RequestParam("test_audio") MultipartFile testAudio
    ) throws Exception {

        M2Response response =
                m2Client.analyze(referenceAudio, testAudio);

        return ResponseEntity.ok(response);
    }
}
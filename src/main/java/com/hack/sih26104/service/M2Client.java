package com.hack.sih26104.service;

import com.hack.sih26104.dto.M2Response;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;

@Service
public class M2Client {

    private final RestTemplate restTemplate;

    public M2Client(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // =========================================================
    // METHOD 1: Existing M2 testing
    // /test/m2 uses this method
    // =========================================================

    public M2Response analyze(
            MultipartFile referenceAudio,
            MultipartFile testAudio
    ) throws IOException {

        ByteArrayResource referenceResource =
                new ByteArrayResource(referenceAudio.getBytes()) {

                    @Override
                    public String getFilename() {
                        return referenceAudio.getOriginalFilename();
                    }
                };

        ByteArrayResource testResource =
                new ByteArrayResource(testAudio.getBytes()) {

                    @Override
                    public String getFilename() {
                        return testAudio.getOriginalFilename();
                    }
                };

        return sendToM2(referenceResource, testResource);
    }


    // =========================================================
    // METHOD 2: Real /analyze workflow
    // Reference audio is temporarily stored in M3 resources
    // =========================================================

    public M2Response analyze(
            MultipartFile testAudio
    ) throws IOException {

        InputStream referenceStream =
                getClass()
                        .getClassLoader()
                        .getResourceAsStream("audio/reference.wav");

        if (referenceStream == null) {
            throw new IOException(
                    "reference.wav not found in src/main/resources"
            );
        }

        byte[] referenceBytes =
                referenceStream.readAllBytes();

        ByteArrayResource referenceResource =
                new ByteArrayResource(referenceBytes) {

                    @Override
                    public String getFilename() {
                        return "reference.wav";
                    }
                };

        ByteArrayResource testResource =
                new ByteArrayResource(testAudio.getBytes()) {

                    @Override
                    public String getFilename() {
                        return testAudio.getOriginalFilename();
                    }
                };

        return sendToM2(referenceResource, testResource);
    }


    // =========================================================
    // COMMON M2 REQUEST
    // =========================================================

    private M2Response sendToM2(
            ByteArrayResource referenceResource,
            ByteArrayResource testResource
    ) {

        MultiValueMap<String, Object> body =
                new LinkedMultiValueMap<>();

        body.add("reference_audio", referenceResource);
        body.add("test_audio", testResource);

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(
                MediaType.MULTIPART_FORM_DATA
        );

        HttpEntity<MultiValueMap<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<M2Response> response =
                restTemplate.exchange(
                        "http://localhost:8001/ai/analyze",
                        HttpMethod.POST,
                        request,
                        M2Response.class
                );

        return response.getBody();
    }
}
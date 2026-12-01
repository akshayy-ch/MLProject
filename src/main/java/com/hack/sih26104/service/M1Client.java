package com.hack.sih26104.service;

import com.hack.sih26104.dto.M1Response;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class M1Client {

    private final RestTemplate restTemplate;

    public M1Client(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public M1Response detect(MultipartFile audio) throws IOException {

        ByteArrayResource audioResource =
                new ByteArrayResource(audio.getBytes()) {

                    @Override
                    public String getFilename() {
                        return audio.getOriginalFilename();
                    }
                };

        MultiValueMap<String, Object> body =
                new LinkedMultiValueMap<>();

        body.add("file", audioResource);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.MULTIPART_FORM_DATA);

        HttpEntity<MultiValueMap<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<M1Response> response =
                restTemplate.exchange(
                        "http://localhost:8000/detect",
                        HttpMethod.POST,
                        request,
                        M1Response.class
                );

        return response.getBody();
    }
}
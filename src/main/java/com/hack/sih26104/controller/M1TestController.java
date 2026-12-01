package com.hack.sih26104.controller;

import com.hack.sih26104.dto.M1Response;
import com.hack.sih26104.service.M1Client;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/test")
public class M1TestController {

    private final M1Client m1Client;

    public M1TestController(M1Client m1Client) {
        this.m1Client = m1Client;
    }

    @PostMapping("/m1")
    public ResponseEntity<M1Response> testM1(
            @RequestParam("file") MultipartFile file) throws Exception {

        return ResponseEntity.ok(m1Client.detect(file));
    }
}
package com.projects.urlshortener.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping
    public Map<String, String> getToken() {

        return Map.of(
                "access_token",
                "dummy-test-token-123"
        );
    }
}

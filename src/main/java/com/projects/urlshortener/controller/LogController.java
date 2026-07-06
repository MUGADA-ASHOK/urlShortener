package com.projects.urlshortener.controller;

import com.projects.urlshortener.dto.LogRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/logs")
public class LogController {

    @PostMapping
    public ResponseEntity<String> log(
            @RequestHeader("Authorization") String auth,
            @RequestBody LogRequest request) {

        System.out.println("TOKEN = " + auth);
        System.out.println(request.getStack());
        System.out.println(request.getLevel());
        System.out.println(request.getPkg());
        System.out.println(request.getMessage());

        return ResponseEntity.ok("Received");
    }
}

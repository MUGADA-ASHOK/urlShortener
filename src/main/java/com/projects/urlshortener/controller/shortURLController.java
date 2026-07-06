package com.projects.urlshortener.controller;

import com.projects.urlshortener.dto.UrlShortRequest;
import com.projects.urlshortener.dto.UrlShortResponse;
import com.projects.urlshortener.service.ShortURLService;
import com.projects.urlshortener.util.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/shorturls")
public class shortURLController {
    private final ShortURLService shortURLService;
    public shortURLController(ShortURLService shortURLService) {
        this.shortURLService = shortURLService;
    }

    @PostMapping
    public ResponseEntity<UrlShortResponse> generateShortUrl(@RequestBody UrlShortRequest urlShortRequest){
        UrlShortResponse urlShortResponse = shortURLService.longUrlToShortUrl(urlShortRequest.getLongUrl(),urlShortRequest.getValidity());
        Logger.log(
                "backend",
                "info",
                "controller",
                "Received POST /shorturls"
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(urlShortResponse);
    }

    @GetMapping("/{shortUrl}")
    public ResponseEntity<Void> getShortUrl(@PathVariable("shortUrl") String shortUrl){
        String longUrl = shortURLService.getLongUrl(shortUrl);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(longUrl)).build();
    }
}

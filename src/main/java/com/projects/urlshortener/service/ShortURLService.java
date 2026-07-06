package com.projects.urlshortener.service;

import com.projects.urlshortener.dto.ErrorResponse;
import com.projects.urlshortener.dto.UrlShortResponse;
import com.projects.urlshortener.enitity.URLShortener;
import com.projects.urlshortener.exception.ResourceNotFoundException;
import com.projects.urlshortener.exception.ShortURLCollisionException;
import com.projects.urlshortener.exception.UrlExpiredException;
import com.projects.urlshortener.repository.UrlShortenerRepository;
import com.projects.urlshortener.util.GenerateShortUrl;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ShortURLService {
    private final UrlShortenerRepository urlShortenerRepository;
    public ShortURLService(UrlShortenerRepository urlShortenerRepository) {
        this.urlShortenerRepository = urlShortenerRepository;
    }
    public UrlShortResponse longUrlToShortUrl(String longUrl,Integer validity) {
        String shortURL = GenerateShortUrl.generateShortUrl(longUrl);
        if(urlShortenerRepository.findByShortUrl(shortURL).isPresent()) {
            throw new ShortURLCollisionException("generated short url is already exists, trying another random url");
        }
        URLShortener  urlShortener = new URLShortener();
        urlShortener.setShortUrl(shortURL);
        urlShortener.setCreatedAt(LocalDateTime.now());
        urlShortener.setExpiresAt(urlShortener.getCreatedAt().plusMinutes(validity));
        urlShortener.setLongUrl(longUrl);
        urlShortenerRepository.save(urlShortener);
        UrlShortResponse urlShortResponse = new UrlShortResponse();
        urlShortResponse.setShortUrl(shortURL);
        urlShortResponse.setCreatedAt(LocalDateTime.now());
        urlShortResponse.setExpiresAt(LocalDateTime.now().plusMinutes(validity));
        urlShortResponse.setLongUrl(longUrl);
        return urlShortResponse;
    }

    public String getLongUrl(String shortUrl) {
        URLShortener  urlShortener = urlShortenerRepository.findByShortUrl(shortUrl).orElseThrow(()-> new ResourceNotFoundException("Enter a valid short url for the long url"));
        if(LocalDateTime.now().isAfter(urlShortener.getExpiresAt())) {
            throw new UrlExpiredException("the short url for this long url is expired, try to get another short url");
        }
        return urlShortener.getLongUrl();
    }
}

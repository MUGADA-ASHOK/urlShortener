package com.projects.urlshortener.repository;

import com.projects.urlshortener.enitity.URLShortener;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UrlShortenerRepository extends JpaRepository<URLShortener,Long> {
    Optional<URLShortener> findByShortUrl(String shortUrl);
}

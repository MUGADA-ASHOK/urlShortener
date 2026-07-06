package com.projects.urlshortener.exception;

public class ShortURLCollisionException extends RuntimeException {
    public ShortURLCollisionException(String message) {
        super(message);
    }
}

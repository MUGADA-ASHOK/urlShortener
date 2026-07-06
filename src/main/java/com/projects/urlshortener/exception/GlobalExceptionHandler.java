package com.projects.urlshortener.exception;

import com.projects.urlshortener.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse(404,"not found",ex.getMessage()));
    }
    @ExceptionHandler(ShortURLCollisionException.class)
    public ResponseEntity<ErrorResponse> handleShortURLCollisionException(ShortURLCollisionException ex){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(new ErrorResponse(409,"already exists",ex.getMessage()));
    }
    @ExceptionHandler(UrlExpiredException.class)
    public ResponseEntity<ErrorResponse> handleUrlExpiredException(UrlExpiredException ex){
        return ResponseEntity.status(HttpStatus.GONE).body(new ErrorResponse(410,"expired",ex.getMessage()));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex){
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ErrorResponse(500,ex.getMessage(),ex.getMessage()));
    }
}

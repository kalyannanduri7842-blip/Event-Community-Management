package com.eventsphere.exception;

import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

public class EventSphereExceptions {
    public static class ResourceNotFoundException extends RuntimeException {
        public ResourceNotFoundException(String msg) { super(msg); }
    }
    public static class ConflictException extends RuntimeException {
        public ConflictException(String msg) { super(msg); }
    }
    public static class BadRequestException extends RuntimeException {
        public BadRequestException(String msg) { super(msg); }
    }
    public static class TooManyRequestsException extends RuntimeException {
        public TooManyRequestsException(String msg) { super(msg); }
    }

    @RestControllerAdvice
    public static class GlobalExceptionHandler {
        private ResponseEntity<Map<String, Object>> build(HttpStatus status, String message) {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("success", false);
            body.put("status", status.value());
            body.put("message", message);
            body.put("timestamp", Instant.now().toString());
            return ResponseEntity.status(status).body(body);
        }

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<Map<String, Object>> notFound(ResourceNotFoundException ex) { return build(HttpStatus.NOT_FOUND, ex.getMessage()); }
        @ExceptionHandler({ConflictException.class, DataIntegrityViolationException.class})
        public ResponseEntity<Map<String, Object>> conflict(RuntimeException ex) { return build(HttpStatus.CONFLICT, ex.getMessage()); }
        @ExceptionHandler({BadRequestException.class, IllegalArgumentException.class, ConstraintViolationException.class})
        public ResponseEntity<Map<String, Object>> badRequest(Exception ex) { return build(HttpStatus.BAD_REQUEST, ex.getMessage()); }
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> validation(MethodArgumentNotValidException ex) {
            return build(HttpStatus.BAD_REQUEST, ex.getBindingResult().getFieldErrors().stream().map(f -> f.getField() + ": " + f.getDefaultMessage()).findFirst().orElse("Validation error"));
        }
        @ExceptionHandler(AccessDeniedException.class)
        public ResponseEntity<Map<String, Object>> forbidden(AccessDeniedException ex) { return build(HttpStatus.FORBIDDEN, ex.getMessage()); }
        @ExceptionHandler(TooManyRequestsException.class)
        public ResponseEntity<Map<String, Object>> rateLimit(TooManyRequestsException ex) { return build(HttpStatus.TOO_MANY_REQUESTS, ex.getMessage()); }
        @ExceptionHandler(Exception.class)
        public ResponseEntity<Map<String, Object>> generic(Exception ex) { return build(HttpStatus.INTERNAL_SERVER_ERROR, "Server error: " + ex.getMessage()); }
    }
}

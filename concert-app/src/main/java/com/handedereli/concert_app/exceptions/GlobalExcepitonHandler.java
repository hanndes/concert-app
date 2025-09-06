package com.handedereli.concert_app.exceptions;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;

@Slf4j
@RestControllerAdvice
public class GlobalExcepitonHandler {


    private ResponseEntity<ErrorResponse> build(HttpStatus status, String errorCode, String message, ServletWebRequest request) {
        ErrorResponse error = new ErrorResponse(
                message,
                errorCode,
                request.getRequest().getRequestURI()
        );
        return ResponseEntity.status(status).body(error);
    }
}

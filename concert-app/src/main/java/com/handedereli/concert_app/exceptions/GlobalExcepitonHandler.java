package com.handedereli.concert_app.exceptions;


import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;

@Slf4j
@RestControllerAdvice
public class GlobalExcepitonHandler {

    @ExceptionHandler(InsufficientBalanceException.class)
    public ResponseEntity<ErrorResponse> handleInsufficientBalance(
            InsufficientBalanceException ex,
            ServletWebRequest request
    ) {
        log.warn("Yetersiz bütçe hatası: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "INSUFFICIENT_BALANCE", ex.getMessage(), request);
    }

    @ExceptionHandler(NoAvailableTicketsException.class)
    public ResponseEntity<ErrorResponse> handleNoAvailableTickets(
            NoAvailableTicketsException ex,
            ServletWebRequest request
    ) {
        log.warn("Bilet kalmadı hatası: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, "NO_AVAILABLE_TICKETS", ex.getMessage(), request);
    }


    private ResponseEntity<ErrorResponse> build(HttpStatus status, String errorCode, String message, ServletWebRequest request) {
        ErrorResponse error = new ErrorResponse(
                message,
                errorCode,
                request.getRequest().getRequestURI()
        );
        return ResponseEntity.status(status).body(error);
    }
}

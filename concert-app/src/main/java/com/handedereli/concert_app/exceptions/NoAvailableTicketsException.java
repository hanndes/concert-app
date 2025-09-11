package com.handedereli.concert_app.exceptions;

public class NoAvailableTicketsException extends RuntimeException {
    public NoAvailableTicketsException(String message) {
        super(message);
    }
}

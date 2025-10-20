package com.raphaelmb.events.exceptions;

public class UserIndicatorNotFound extends RuntimeException {
    public UserIndicatorNotFound() {
        super("Indicator not found");
    }
}

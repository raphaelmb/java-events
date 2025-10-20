package com.raphaelmb.events.exceptions;

public class SubscriptionAlreadyExistsException extends RuntimeException {
    public SubscriptionAlreadyExistsException() {
        super("Subscription already exists");
    }
}

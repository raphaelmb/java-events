package com.raphaelmb.events.exceptions;

public class SelfReferralNotAllowedException extends RuntimeException {
    public SelfReferralNotAllowedException() {
        super("Self referral is not allowed");
    }
}

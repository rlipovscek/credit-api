package com.infuse.credito.exception;

public class CreditoNotFoundException extends RuntimeException {

    public CreditoNotFoundException(String identify) {
        super("Not found credits to identify: " + identify);
    }
}

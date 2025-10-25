package com.order_tracking_system.exception;

import lombok.Getter;

@Getter
public class OrderDataServiceDataException extends RuntimeException {

    private final String errorCode;
    private final String details;


    public OrderDataServiceDataException(String message, String errorCode) {
        super(message);
        this.details = null;
        this.errorCode = errorCode;
    }

    public OrderDataServiceDataException(String message, String errorCode, String details) {
        super(message);
        this.errorCode = errorCode;
        this.details = details;
    }
}


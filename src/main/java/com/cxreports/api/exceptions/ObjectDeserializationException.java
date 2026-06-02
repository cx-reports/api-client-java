package com.cxreports.api.exceptions;

public class ObjectDeserializationException extends ApiException {
    public ObjectDeserializationException(String message) {
        super("Failed to deserialize object. ", message);
    }
}

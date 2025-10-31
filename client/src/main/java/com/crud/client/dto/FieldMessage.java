package com.crud.client.dto;

public class FieldMessage {
    private final String fildName;
    private final String message;

    
    public FieldMessage(String fildName, String message) {
        this.fildName = fildName;
        this.message = message;
    }

    public String getFildName() {
        return fildName;
    }

    public String getMessage() {
        return message;
    }
}

package com.nunes.Impulso.exeptions.busines;

public class BusinessException extends RuntimeException {
    private final Code code;

    public BusinessException(Code code, String message) {
        super(message);
        this.code = code;
    }

}
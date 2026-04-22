package com.nunes.Impulso.exeptions.busines;

public class NotFound extends BusinessException {
    public NotFound(String message) {
        super(Code.NOT_FOUND, message);
    };
}
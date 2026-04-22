package com.nunes.Impulso.exeptions.busines;

public enum Code {
    USER_NOT_FOUND(404),
    GOAL_NOT_FOUND(404),
    DAILY_CHECK_NOT_FOUND(404),
    NOT_FOUND(404);

    private final int code;

    Code(int code) {
        this.code = code;
    }
}
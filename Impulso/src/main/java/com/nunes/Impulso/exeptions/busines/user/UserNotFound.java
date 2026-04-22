package com.nunes.Impulso.exeptions.busines.user;

import com.nunes.Impulso.exeptions.busines.BusinessException;
import com.nunes.Impulso.exeptions.busines.Code;

public class UserNotFound extends BusinessException {
    public UserNotFound(String message) {
        super(Code.USER_NOT_FOUND, message);
    };
}

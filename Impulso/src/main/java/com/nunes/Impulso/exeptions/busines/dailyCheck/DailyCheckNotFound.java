package com.nunes.Impulso.exeptions.busines.dailyCheck;

import com.nunes.Impulso.exeptions.busines.BusinessException;
import com.nunes.Impulso.exeptions.busines.Code;

public class DailyCheckNotFound extends BusinessException {
    public DailyCheckNotFound(String message) {
        super(Code.DAILY_CHECK_NOT_FOUND, message);
    }
}

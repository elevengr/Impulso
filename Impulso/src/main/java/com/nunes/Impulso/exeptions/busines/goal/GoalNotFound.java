package com.nunes.Impulso.exeptions.busines.goal;

import com.nunes.Impulso.exeptions.busines.BusinessException;
import com.nunes.Impulso.exeptions.busines.Code;

public class GoalNotFound extends BusinessException {
    public GoalNotFound(String message) {
        super(Code.GOAL_NOT_FOUND, message);
    }
}

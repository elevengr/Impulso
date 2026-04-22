package com.nunes.Impulso.exeptions;

import com.nunes.Impulso.exeptions.busines.dailyCheck.DailyCheckNotFound;
import com.nunes.Impulso.exeptions.busines.goal.GoalNotFound;
import com.nunes.Impulso.exeptions.busines.user.UserNotFound;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<?> handleUserNotFound(UserNotFound ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(GoalNotFound.class)
    public ResponseEntity<?> handleGoalNotFound(GoalNotFound ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }

    @ExceptionHandler(DailyCheckNotFound.class)
    public ResponseEntity<?> handleDailyCheckNotFound(DailyCheckNotFound ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }
}
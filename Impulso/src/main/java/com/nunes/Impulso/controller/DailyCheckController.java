package com.nunes.Impulso.controller;

import com.nunes.Impulso.domain.daily_check.DailyCheck;
import com.nunes.Impulso.exeptions.busines.Code;
import com.nunes.Impulso.service.DailyCheckService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/daily-check")
@RestController
@RequiredArgsConstructor
public class DailyCheckController {
    @Autowired
    private DailyCheckService dailyCheckService;

    @PostMapping("/complete")
    public ResponseEntity<String> completeDailyCheck (@RequestHeader("Authorization") String Token) {
        String message = dailyCheckService.completeDailyCheck(Token);
        return ResponseEntity.status(201).body(message);
    }

    @GetMapping("/search")
    public ResponseEntity<List<DailyCheck>> getDailyCheck (@RequestHeader("Authorization") String Token) {
        return ResponseEntity.status(200).body(dailyCheckService.getDailyCheckByUserId(Token));
    }
}

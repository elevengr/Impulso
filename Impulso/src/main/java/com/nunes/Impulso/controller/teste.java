package com.nunes.Impulso.controller;

import com.nunes.Impulso.core.Streak;
import com.nunes.Impulso.core.SuccessRate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/teste")
public class teste {
    @Autowired
    private Streak streak;

    @Autowired
    private SuccessRate successRate;

    @GetMapping("/streak")
    public void test () {
        streak.calculateStreak();
    }

    @PostMapping("/success")
    public Double testSuccessRate (@RequestBody Integer intervalDays, @RequestHeader("Authorization") String Token) {
        return successRate.calculateSuccessRate(intervalDays, Token);
    }
}

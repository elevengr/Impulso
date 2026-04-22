package com.nunes.Impulso.controller;

import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.service.GoalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/goal")
@RequiredArgsConstructor
public class GoalController {
    private final GoalService goalService;

    @PostMapping("/create")
    public ResponseEntity<String> createGoal(@RequestBody Goal goal, @RequestHeader("Authorization") String token) {
        return ResponseEntity.status(201).body(goalService.createGoal(goal, token));
    }
}

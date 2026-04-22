package com.nunes.Impulso.controller;


import com.nunes.Impulso.core.AgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/teste")
public class teste {

    @Autowired
    private AgentService agentService;

    @GetMapping("/decision")
    public void decision (@RequestHeader("Authorization") String userId) {
        agentService.processAction(UUID.fromString(userId));
    }

    @GetMapping("/learn")
    public void learn () {
        agentService.processLearn();
    }
}

package com.nunes.Impulso.controller;

import com.nunes.Impulso.domain.users.Users;
import com.nunes.Impulso.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/create")
    public ResponseEntity<String> createUser (@RequestBody Users user) {
        return ResponseEntity.status(201).body(userService.createUser(user));
    };

    @GetMapping("/login")
    public ResponseEntity<String> loginUser (@RequestBody String email) {
        return ResponseEntity.status(200).body(userService.loginUser(email));
    }
}

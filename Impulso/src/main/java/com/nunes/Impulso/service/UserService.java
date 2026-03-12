package com.nunes.Impulso.service;

import com.nunes.Impulso.domain.users.Users;
import com.nunes.Impulso.repository.UserRepository;
import com.nunes.Impulso.security.JWTService;
import lombok.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public ResponseEntity<String> createUser (Users user) {
        Users userToSave = new Users();

        userToSave.setName(user.getName());
        userToSave.setEmail(user.getEmail());
        userToSave.setPreferredTime(user.getPreferredTime());

        userRepository.save(userToSave);

        String userIdToString = userToSave.getId().toString();

        return ResponseEntity.status(201).body(JWTService.generateToken(userIdToString));
    };

    public ResponseEntity<String> loginUser (String email) {
        Users userToLogin = userRepository.findByEmail(email);

        if (userToLogin == null) {
            return ResponseEntity.status(404).body("User not found");
        }

        String userIdToString = userToLogin.getId().toString();

        return ResponseEntity.status(200).body(JWTService.generateToken(userIdToString));
    }
}

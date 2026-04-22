package com.nunes.Impulso.service;

import com.nunes.Impulso.domain.users.Users;
import com.nunes.Impulso.exeptions.busines.user.UserNotFound;
import com.nunes.Impulso.repository.UserRepository;
import com.nunes.Impulso.security.JWTService;
import lombok.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public String createUser (Users user) {
        Users userToSave = new Users();

        userToSave.setName(user.getName());
        userToSave.setEmail(user.getEmail());

        userRepository.save(userToSave);

        String userIdToString = userToSave.getId().toString();

        return JWTService.generateToken(userIdToString);
    };

    public String loginUser (String email) {
        Users userToLogin = userRepository.findByEmail(email);

        if (userToLogin == null) {
            throw new UserNotFound("User not found");
        }

        String userIdToString = userToLogin.getId().toString();

        return JWTService.generateToken(userIdToString);
    }
}

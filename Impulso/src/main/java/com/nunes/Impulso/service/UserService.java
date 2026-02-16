package com.nunes.Impulso.service;

import com.nunes.Impulso.domain.users.Users;
import com.nunes.Impulso.repository.UserRepository;
import lombok.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void createUser (Users user) {
        Users userToSave = new Users();

        userToSave.setName(user.getName());
        userToSave.setEmail(user.getEmail());
        userToSave.setPreferred_time(user.getPreferred_time());

        userRepository.save(userToSave);
    };
}

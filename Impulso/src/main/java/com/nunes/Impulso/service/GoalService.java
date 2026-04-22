package com.nunes.Impulso.service;

import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.domain.users.Users;
import com.nunes.Impulso.exeptions.busines.user.UserNotFound;
import com.nunes.Impulso.repository.GoalRepository;
import com.nunes.Impulso.repository.UserRepository;
import com.nunes.Impulso.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.http2.Http2Protocol;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GoalService {
    private final GoalRepository goalRepository;
    private final UserRepository userRepository;

    public String createGoal(Goal goal, String Token) {
        Goal goalToSave = new Goal();

        String userId = JWTService.extractData(Token);
        UUID userIdUUID = UUID.fromString(userId);

        Users user = userRepository.findById(userIdUUID).orElse(null);

        if (user == null) {
            throw new UserNotFound("User not found");
        }

        goalToSave.setName(goal.getName());
        goalToSave.setDescription(goal.getDescription());
        goalToSave.setUser(user);

        goalRepository.save(goalToSave);

        return "Goal created successfully";
    }
}

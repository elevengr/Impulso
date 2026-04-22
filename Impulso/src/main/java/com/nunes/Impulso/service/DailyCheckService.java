package com.nunes.Impulso.service;

import com.nunes.Impulso.domain.daily_check.DailyCheck;
import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.domain.users.Users;
import com.nunes.Impulso.exeptions.busines.dailyCheck.DailyCheckNotFound;
import com.nunes.Impulso.exeptions.busines.goal.GoalNotFound;
import com.nunes.Impulso.exeptions.busines.user.UserNotFound;
import com.nunes.Impulso.repository.DailyCheckRepository;
import com.nunes.Impulso.repository.GoalRepository;
import com.nunes.Impulso.repository.UserRepository;
import com.nunes.Impulso.security.JWTService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DailyCheckService {

    DailyCheck dailyCheckToSave = new DailyCheck();

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private GoalRepository goalRepository;
    @Autowired
    private DailyCheckRepository dailyCheckRepository;

    public String completeDailyCheck (String Token) {
        dailyCheckToSave.setCompleted(true);

        String userId = JWTService.extractData(Token);

        Users user = userRepository.findById(UUID.fromString(userId)).orElse(null);

        if (user == null) {
            throw new UserNotFound("User not found");
        }

        dailyCheckToSave.setUser(user);

        Goal goal = goalRepository.findByUserId(UUID.fromString(userId));

        if (goal == null) {
            throw new GoalNotFound("User does not have a goal");
        }

        dailyCheckToSave.setGoal(goal);

        dailyCheckToSave.setCheckDate(new Timestamp(System.currentTimeMillis()));

        dailyCheckRepository.save(dailyCheckToSave);

        return "Daily check completed";
    }

    public List<DailyCheck> getDailyCheckByUserId (String Token) {
        String userId = JWTService.extractData(Token);

        List<DailyCheck> dailyCheck = dailyCheckRepository.findAllByUserId(UUID.fromString(userId));

        if (dailyCheck == null) {
            throw new DailyCheckNotFound("User does not have a daily check");
        }

        return dailyCheck;
    }
}

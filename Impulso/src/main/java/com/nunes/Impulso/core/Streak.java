package com.nunes.Impulso.core;

import com.nunes.Impulso.domain.daily_check.DailyCheck;
import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.repository.DailyCheckRepository;
import com.nunes.Impulso.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Service
public class Streak {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private DailyCheckRepository dailyCheckRepository;

    public void calculateStreak() {
        double p = 1;
        double alpha = 0.5;
        double retain = 0.7;

        List<Goal> goalList = goalRepository.findAll();

        LocalDateTime startDay = LocalDate.now().atStartOfDay();
        LocalDateTime endDay = LocalDate.now().atTime(LocalTime.MAX);

        for (Goal goal : goalList) {
            UUID goalId = goal.getId();

            List<DailyCheck> dailyCheckList = dailyCheckRepository.findByGoalId(goalId);

            for (DailyCheck dailyCheck : dailyCheckList) {
                double currentStreak = goal.getCurrentStreak();

                if (dailyCheck.getCompleted().equals(true)) {

                    boolean dayDateChecked = dailyCheck.getCheckDate().after(Timestamp.valueOf(startDay)) &&
                            dailyCheck.getCheckDate().before(Timestamp.valueOf(endDay));

                    if (dayDateChecked) {
                        double newStreak = currentStreak + p * (1 + alpha * Math.log(currentStreak + 1));

                        goal.setCurrentStreak(newStreak);
                    }
                } else {
                    double newStreak = currentStreak * retain;

                    System.out.println("New Streak: " + newStreak);

                    goal.setCurrentStreak(newStreak);
                }
            }

            goalRepository.save(goal);
        }
    }
}

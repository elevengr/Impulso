package com.nunes.Impulso.core;

import com.nunes.Impulso.domain.daily_check.DailyCheck;
import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.repository.DailyCheckRepository;
import com.nunes.Impulso.repository.GoalRepository;
import com.nunes.Impulso.security.JWTService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class SuccessRate {

    @Autowired
    private DailyCheckRepository dailyCheckRepository;

    @Autowired
    private GoalRepository goalRepository;

    public double calculateSuccessRate(Integer intervalDays, String Token) {
        UUID userId = UUID.fromString(JWTService.extractData(Token));

        List<Goal> allGoal = goalRepository.findAllByUserId(userId);

        if (allGoal.isEmpty()) {
            System.out.println("No goals found");
        }

        int successCount = 0;
        int totalChecks = 0;

        for (Goal goal : allGoal) {
            UUID goalId = goal.getId();

            List<DailyCheck> allDailyChecks = dailyCheckRepository.findByGoalId(goalId);

            if (allDailyChecks.isEmpty()) {
               System.out.println("No daily checks found for goal ID");
            }

            LocalDate startDate = LocalDate.now();
            LocalDate endDate = startDate.minusDays(intervalDays);

            for (DailyCheck dailyCheck : allDailyChecks) {
                LocalDate checkDate = dailyCheck.getCheckDate().toLocalDateTime().toLocalDate();

                // !checkDate.isAfter(startDate) && !checkDate.isBefore(endDate) --> (>= startDate && <= endDate)
                boolean dayDateChecked = !checkDate.isAfter(startDate) && !checkDate.isBefore(endDate);

                if (dayDateChecked) {
                    totalChecks += 1;
                }

                if (dailyCheck.getCompleted() && dayDateChecked) {
                    successCount++;
                }
            }
        }
        double res = (double) successCount / totalChecks;

        return Math.round(res * 100.0);
    }
}
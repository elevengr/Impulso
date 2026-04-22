package com.nunes.Impulso.core;

import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.domain.goal.GoalFeature;
import com.nunes.Impulso.exeptions.busines.NotFound;
import com.nunes.Impulso.exeptions.busines.goal.GoalNotFound;
import com.nunes.Impulso.repository.GoalFeatureRepository;
import com.nunes.Impulso.repository.GoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalTime;
import java.util.UUID;

@Service
public class StreakService {

    @Autowired
    private GoalRepository goalRepository;

    @Autowired
    private GoalFeatureRepository goalFeatureRepository;

    public void processDailyUpdate(UUID goalId, boolean isCompleted) {
        Goal goal = goalRepository.findById(goalId).orElse(null);

        if (goal == null) {
            throw new GoalNotFound("Goal not localization");
        }

        GoalFeature goalFeature = goalFeatureRepository.findByGoalId(goalId);

        if (goalFeature == null) throw new NotFound("Goal feature not found");

        double alphaSuccess = 0.2;
        double alphaConsistence = 0.3;
        double alphaFailure = 0.6;
        double retainStreak = 0.8;
        double alphaEnergy = 0.4;

        if (isCompleted) {

            double current = goalFeature.getEmaCurrentStreak();

            double increment = 1.0 + 0.5 * Math.log(current + 1.0);
            goalFeature.setEmaCurrentStreak(current + increment);

            double newCons = alphaConsistence + (goalFeature.getEmaConsistency() * (1.0 - alphaConsistence));
            goalFeature.setEmaConsistency(newCons);

            double newSuccessRate = alphaSuccess + (goalFeature.getSuccessRate() * (1.0 - alphaSuccess));
            goalFeature.setSuccessRate(newSuccessRate);

            goalFeature.setEmaFailure(goalFeature.getEmaFailure() * 0.5);

            double dailyEnergy = calculateEnergyDay(goal.getPreferenceTime());
            double newEmaEnergy = (dailyEnergy * alphaEnergy) + (goalFeature.getEmaEnergy() * (1.0 - alphaEnergy));
            goalFeature.setEmaEnergy(newEmaEnergy);

        } else {

            goalFeature.setEmaCurrentStreak(goalFeature.getEmaCurrentStreak() * retainStreak);

            double newCons = alphaConsistence + (goalFeature.getEmaConsistency() * (1.0 - alphaConsistence));
            goalFeature.setEmaConsistency(newCons);

            double newSuccessRate = (0.0 * alphaSuccess) + (goalFeature.getSuccessRate() * (1.0 - alphaSuccess));
            goalFeature.setSuccessRate(newSuccessRate);

            double newFailure = alphaFailure + (goalFeature.getEmaFailure() * (1.0 - alphaFailure));
            goalFeature.setEmaFailure(newFailure);

            goalFeature.setEmaEnergy(goalFeature.getEmaEnergy() * 0.7);

        }

        goalFeatureRepository.save(goalFeature);
    }

    private double calculateEnergyDay(LocalTime preferenceTime) {
        LocalTime now = LocalTime.now();

        if (now.isBefore(preferenceTime)) {
            return 1.0;
        }

        long totalWindowMinutes = Duration.between(preferenceTime, LocalTime.MAX).toMinutes();
        long minutesAfter = Duration.between(preferenceTime, now).toMinutes();

        if (totalWindowMinutes <= 0) return 0.5;

        double score = 1.0 - ((double) minutesAfter / totalWindowMinutes);
        return Math.max(0.0, score);
    }
}
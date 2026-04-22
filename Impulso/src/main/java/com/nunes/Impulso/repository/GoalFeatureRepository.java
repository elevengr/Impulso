package com.nunes.Impulso.repository;

import com.nunes.Impulso.domain.goal.GoalFeature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GoalFeatureRepository extends JpaRepository <GoalFeature, UUID> {

   GoalFeature findByUserId(UUID userId);

    GoalFeature findByGoalId(UUID goalId);
}

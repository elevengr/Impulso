package com.nunes.Impulso.repository;

import com.nunes.Impulso.domain.goal.Goal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface GoalRepository extends JpaRepository <Goal, UUID> {

}

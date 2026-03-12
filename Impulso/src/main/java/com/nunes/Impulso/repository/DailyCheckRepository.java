package com.nunes.Impulso.repository;

import com.nunes.Impulso.domain.daily_check.DailyCheck;
import com.nunes.Impulso.domain.users.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DailyCheckRepository extends JpaRepository <DailyCheck, UUID> {

    List<DailyCheck> findAllByUserId(UUID uuid);

    List<DailyCheck> findAllById(UUID goalId);

    List<DailyCheck> findByGoalId(UUID goalId);
}

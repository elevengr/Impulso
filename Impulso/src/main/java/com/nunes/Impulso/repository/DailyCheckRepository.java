package com.nunes.Impulso.repository;

import com.nunes.Impulso.domain.daily_check.DailyCheck;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DailyCheckRepository extends JpaRepository <DailyCheck, UUID> {

}

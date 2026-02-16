package com.nunes.Impulso.domain.daily_check;

import com.nunes.Impulso.domain.goal.Goal;
import com.nunes.Impulso.domain.users.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.UUID;

@Table(name = "daily_check")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DailyCheck {
    @Id
    @GeneratedValue
    private UUID id;

    private Timestamp check_date;
    private Boolean completed;

    @JoinColumn(name = "user_id")
    @ManyToOne
    private Users user_id;

    @JoinColumn(name = "goal_id")
    @ManyToOne
    private Goal goal_id;
}

package com.nunes.Impulso.domain.goal;

import com.nunes.Impulso.domain.users.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Table(name = "goal_feature")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GoalFeature {
    @Id
    @GeneratedValue
    private UUID id;

    @JoinColumn(name = "user_id")
    @OneToOne
    private Users user;

    @JoinColumn(name = "goal_id")
    @OneToOne
    private Goal goal;

    @Column(name = "ema_current_streak")
    private Double emaCurrentStreak;

    @Column(name = "success_rate")
    private Double successRate;

    private Double difficulty;

    @Column(name = "ema_energy")
    private Double emaEnergy;

    @Column(name = "ema_consistency")
    private Double emaConsistency;

    @Column(name = "ema_failure")
    private Double emaFailure;

    @Column(name = "last_intervention_type")
    private String lastInterventionType;

    @Column(name = "intervention_confidence")
    private Double interventionConfidence;

}

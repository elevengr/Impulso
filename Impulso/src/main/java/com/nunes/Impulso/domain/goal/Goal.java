package com.nunes.Impulso.domain.goal;

import com.nunes.Impulso.domain.users.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "goal")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Goal {
    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String description;

    @Column(name = "current_streak")
    private Double currentStreak;

    @Column(name = "difficulty")
    private Integer difficulty;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;
}

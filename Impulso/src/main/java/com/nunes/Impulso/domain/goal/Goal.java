package com.nunes.Impulso.domain.goal;

import com.nunes.Impulso.domain.users.Users;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalTime;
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

    @NotBlank(message = "Preferred time is required")
    @Size(min = 5, max = 10, message = "Preferred time must be between 5 and 10 characters")
    @Column(name = "preference_time")
    private LocalTime preferenceTime;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private Users user;
}

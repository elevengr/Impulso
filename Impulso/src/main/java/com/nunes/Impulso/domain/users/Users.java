package com.nunes.Impulso.domain.users;

import com.nunes.Impulso.domain.goal.Goal;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.UUID;

@Entity
@Table(name = "users")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    @Id
    @GeneratedValue
    private UUID id;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    @Pattern(regexp = "^[A-Za-zÀ-ÖØ-öø-ÿ ]+$", message = "Name must contain only letters")
    private String name;

    @NotBlank(message = "Email is required")
    @Size(max = 150, message = "Email must be between 100 and 250 characters")
    @Email
    private String email;

    @NotBlank(message = "Preferred time is required")
    @Size(min = 5, max = 10, message = "Preferred time must be between 5 and 10 characters")
    private String preferred_time;

    @JoinColumn(name = "goal_id")
    @ManyToOne
    private Goal goal_id;
}

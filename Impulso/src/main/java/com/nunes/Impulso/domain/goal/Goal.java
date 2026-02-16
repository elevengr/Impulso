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

    private String description;
    private Number difficulty;

    @OneToOne
    @JoinColumn(name = "user_id")
    private Users user_id;
}

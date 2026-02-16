package com.nunes.Impulso.repository;

import com.nunes.Impulso.domain.users.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<Users, UUID> {

}

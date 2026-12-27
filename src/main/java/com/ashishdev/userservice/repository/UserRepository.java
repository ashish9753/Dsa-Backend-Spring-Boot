package com.ashishdev.userservice.repository;

import com.ashishdev.userservice.entity.UserEntiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntiry, Long> {
    Optional<UserEntiry> findByEmail(String email);
}

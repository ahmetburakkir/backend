package com.example.backendapi.repository;

import com.example.backendapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    // Login için
    Optional<User> findByEmail(String email);

    // Register sırasında email kontrolü için
    boolean existsByEmail(String email);
}

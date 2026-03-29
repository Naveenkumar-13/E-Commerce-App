package com.gqt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gqt.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}
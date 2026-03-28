package com.Spring.security.Spring.security.example.springSecurityTesting.repository;

import com.Spring.security.Spring.security.example.springSecurityTesting.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {
    User findByUsername(String username);
}

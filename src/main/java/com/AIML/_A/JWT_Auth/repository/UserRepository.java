package com.AIML._A.JWT_Auth.repository;

import org.springframework.data.jpa.repository.JpaRepository;

// ✅ Added proper import for User entity
import com.AIML._A.JWT_Auth.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByUsername(String username);
}

package com.rentsphere.backend.repository;

import com.rentsphere.backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    // 🔥 Sirf email se search karna hai security ke liye
    User findByEmail(String email);
}
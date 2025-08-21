package com.example.maintanence_tracker.repo;

import com.example.maintanence_tracker.model.Role;
import com.example.maintanence_tracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByRole(Role role);
    Optional<User> findByUsername(String username);
}

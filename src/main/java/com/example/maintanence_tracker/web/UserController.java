package com.example.maintanence_tracker.web;

import com.example.maintanence_tracker.model.Role;
import com.example.maintanence_tracker.model.User;
import com.example.maintanence_tracker.repo.UserRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {
    private final UserRepository repo;
    public UserController(UserRepository repo) { this.repo = repo; }

    @PostMapping public User create(@RequestBody User u) { return repo.save(u); }
    @GetMapping public List<User> all() { return repo.findAll(); }
    @GetMapping("/role/{role}") public List<User> byRole(@PathVariable Role role) { return repo.findByRole(role); }
}

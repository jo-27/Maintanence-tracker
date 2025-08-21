package com.example.maintanence_tracker;

import com.example.maintanence_tracker.model.Role;
import com.example.maintanence_tracker.model.User;
import com.example.maintanence_tracker.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MaintanenceTrackerApplication {
	public static void main(String[] args) { SpringApplication.run(MaintanenceTrackerApplication.class, args); }

}
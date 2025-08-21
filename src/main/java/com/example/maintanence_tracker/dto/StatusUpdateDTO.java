package com.example.maintanence_tracker.dto;
import com.example.maintanence_tracker.model.Status;
import jakarta.validation.constraints.NotNull;

public record StatusUpdateDTO(@NotNull Status status) {}

package com.example.maintanence_tracker.dto;

import com.example.maintanence_tracker.model.Category;
import jakarta.validation.constraints.*;

public record RequestCreateDTO(
        @NotBlank String title,
        @NotBlank String description,
        @NotNull Category category,
        @NotNull Long tenantId
) {}

package com.traininginsight.training.dto;

import jakarta.validation.constraints.NotNull;

public record TrainingCompletionRequest(
        @NotNull
        Long employeeId,
        @NotNull
        Long courseId,
        boolean completed
) {
}

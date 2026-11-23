package com.traininginsight.training.dto;

import java.util.List;

public record IncompleteTrainingResponse(
        List<Result> results
) {

    public record Result(
            Long courseId,
            String courseTitle,
            String category,
            boolean required,
            String targetDepartment,
            String targetHireType,
            int targetEmployeeCount,
            int incompleteCount,
            int completionRate,
            List<IncompleteEmployeeResponse> employees
    ) {
    }
}

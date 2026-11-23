package com.traininginsight.employee.dto;

import java.util.List;

public record EmployeeTrainingStatusResponse(
        List<EmployeeResult> results
) {

    public record EmployeeResult(
            Long employeeId,
            String name,
            String department,
            String position,
            String hireType,
            List<TargetCourseResult> targetCourses
    ) {
    }

    public record TargetCourseResult(
            Long courseId,
            String title,
            String category,
            boolean required,
            boolean completed,
            String status
    ) {
    }
}

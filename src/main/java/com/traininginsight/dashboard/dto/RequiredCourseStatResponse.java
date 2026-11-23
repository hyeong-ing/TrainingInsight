package com.traininginsight.dashboard.dto;

public record RequiredCourseStatResponse(
        Long courseId,
        String courseTitle,
        int incompleteCount,
        int completionRate
) {
}

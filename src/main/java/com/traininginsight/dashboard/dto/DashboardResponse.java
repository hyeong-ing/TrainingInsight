package com.traininginsight.dashboard.dto;

import java.util.List;

public record DashboardResponse(
        long employeeCount,
        long courseCount,
        long requiredCourseCount,
        int overallCompletionRate,
        int totalIncompleteEmployeeCount,
        List<RequiredCourseStatResponse> requiredCourseStats
) {
}

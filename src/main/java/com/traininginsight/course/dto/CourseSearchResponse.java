package com.traininginsight.course.dto;

import java.util.List;

public record CourseSearchResponse(
        List<Result> results
) {

    public record Result(
            Long courseId,
            String title,
            String category,
            String description,
            boolean required,
            String targetDepartment,
            String targetHireType
    ) {
    }
}

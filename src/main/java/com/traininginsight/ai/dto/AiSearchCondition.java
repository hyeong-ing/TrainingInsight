package com.traininginsight.ai.dto;

public record AiSearchCondition(
        String keyword,
        String category,
        Boolean required,
        String targetDepartment,
        String targetHireType
) {
}

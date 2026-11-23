package com.traininginsight.ai;

import com.traininginsight.ai.dto.AiSearchCondition;

public interface AiClient {

    AiSearchCondition interpretCourseSearchCondition(String query);
}

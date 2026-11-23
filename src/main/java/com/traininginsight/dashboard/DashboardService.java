package com.traininginsight.dashboard;

import com.traininginsight.dashboard.dto.DashboardResponse;
import com.traininginsight.dashboard.dto.RequiredCourseStatResponse;
import com.traininginsight.employee.EmployeeRepository;
import com.traininginsight.training.TrainingService;
import com.traininginsight.training.dto.IncompleteTrainingResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {

    private final EmployeeRepository employeeRepository;
    private final TrainingService trainingService;

    public DashboardResponse getDashboard() {
        List<IncompleteTrainingResponse.Result> courses = trainingService.getIncompleteTrainings().results();
        List<RequiredCourseStatResponse> requiredCourseStats = courses.stream()
                .filter(IncompleteTrainingResponse.Result::required)
                .map(result -> new RequiredCourseStatResponse(
                        result.courseId(),
                        result.courseTitle(),
                        result.incompleteCount(),
                        result.completionRate()
                ))
                .toList();
        int totalIncompleteEmployeeCount = requiredCourseStats.stream()
                .mapToInt(RequiredCourseStatResponse::incompleteCount)
                .sum();

        return new DashboardResponse(
                employeeRepository.count(),
                courses.size(),
                requiredCourseStats.size(),
                calculateOverallCompletionRate(courses),
                totalIncompleteEmployeeCount,
                requiredCourseStats
        );
    }

    private int calculateOverallCompletionRate(List<IncompleteTrainingResponse.Result> courses) {
        int targetEmployeeCount = courses.stream()
                .mapToInt(IncompleteTrainingResponse.Result::targetEmployeeCount)
                .sum();
        if (targetEmployeeCount == 0) {
            return 0;
        }

        int incompleteCount = courses.stream()
                .mapToInt(IncompleteTrainingResponse.Result::incompleteCount)
                .sum();
        int completedCount = targetEmployeeCount - incompleteCount;
        return (int) Math.round((completedCount * 100.0) / targetEmployeeCount);
    }
}

package com.traininginsight.employee;

import com.traininginsight.employee.dto.EmployeeTrainingStatusResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/employees")
public class EmployeeTrainingController {

    private final EmployeeTrainingService employeeTrainingService;

    @GetMapping("/training-status")
    public EmployeeTrainingStatusResponse getTrainingStatuses() {
        return employeeTrainingService.getEmployeeTrainingStatuses();
    }
}

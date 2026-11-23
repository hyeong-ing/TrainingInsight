package com.traininginsight.training;

import com.traininginsight.course.Course;
import com.traininginsight.course.CourseRepository;
import com.traininginsight.employee.Employee;
import com.traininginsight.employee.EmployeeRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TrainingRecordService {

    private final EmployeeRepository employeeRepository;
    private final CourseRepository courseRepository;
    private final TrainingRecordRepository trainingRecordRepository;

    @Transactional
    public void updateCompletion(Long employeeId, Long courseId, boolean completed) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found"));

        if (!course.appliesTo(employee.getDepartment(), employee.getHireType())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Employee is not a target for this course");
        }

        TrainingStatus status = completed ? TrainingStatus.COMPLETED : TrainingStatus.NOT_STARTED;
        List<TrainingRecord> records = trainingRecordRepository.findAllByEmployeeIdAndCourseId(employeeId, courseId);

        if (records.isEmpty()) {
            trainingRecordRepository.save(new TrainingRecord(employee, course, status));
            return;
        }

        records.forEach(record -> record.updateStatus(status));
    }
}

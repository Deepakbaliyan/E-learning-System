package com.elearning.service;

import com.elearning.model.Course;
import com.elearning.model.Enrollment;
import com.elearning.model.User;
import com.elearning.repository.CourseRepository;
import com.elearning.repository.EnrollmentRepository;
import com.elearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public Map<String, Object> enrollStudent(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new RuntimeException("Already enrolled in this course");
        }

        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .build();

        enrollmentRepository.save(enrollment);

        Map<String, Object> result = new HashMap<>();
        result.put("message", "Successfully enrolled");
        result.put("courseId", courseId);
        result.put("courseTitle", course.getTitle());
        return result;
    }

    public List<Map<String, Object>> getStudentEnrollments(Long studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return enrollmentRepository.findByStudent(student).stream()
                .map(e -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", e.getId());
                    map.put("courseId", e.getCourse().getId());
                    map.put("courseTitle", e.getCourse().getTitle());
                    map.put("courseCategory", e.getCourse().getCategory());
                    map.put("courseDifficulty", e.getCourse().getDifficulty());
                    map.put("teacherName", e.getCourse().getTeacher().getFullName());
                    map.put("enrolledAt", e.getEnrolledAt());
                    map.put("progress", e.getProgress());
                    return map;
                }).collect(Collectors.toList());
    }

    public List<Map<String, Object>> getCourseStudents(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return enrollmentRepository.findByCourse(course).stream()
                .map(e -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", e.getId());
                    map.put("studentId", e.getStudent().getId());
                    map.put("studentName", e.getStudent().getFullName());
                    map.put("studentEmail", e.getStudent().getEmail());
                    map.put("enrolledAt", e.getEnrolledAt());
                    map.put("progress", e.getProgress());
                    return map;
                }).collect(Collectors.toList());
    }

    public void unenrollStudent(Long studentId, Long courseId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = enrollmentRepository
                .findByStudentAndCourse(student, course)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        enrollmentRepository.delete(enrollment);
    }

    public Map<String, Object> updateProgress(Long studentId, Long courseId, Double progress) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Enrollment enrollment = enrollmentRepository
                .findByStudentAndCourse(student, course)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        enrollment.setProgress(progress);
        enrollmentRepository.save(enrollment);

        Map<String, Object> result = new HashMap<>();
        result.put("message", "Progress updated");
        result.put("progress", progress);
        return result;
    }
}

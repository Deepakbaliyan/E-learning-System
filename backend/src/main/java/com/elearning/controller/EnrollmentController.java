package com.elearning.controller;

import com.elearning.dto.ApiResponse;
import com.elearning.model.User;
import com.elearning.repository.UserRepository;
import com.elearning.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;
    private final UserRepository userRepository;

    @PostMapping("/{courseId}")
    public ResponseEntity<?> enroll(
            @PathVariable Long courseId,
            Authentication auth) {
        try {
            User user = getUser(auth);
            return ResponseEntity.ok(
                    enrollmentService.enrollStudent(user.getId(), courseId));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/my")
    public ResponseEntity<?> myEnrollments(Authentication auth) {
        User user = getUser(auth);
        return ResponseEntity.ok(
                enrollmentService.getStudentEnrollments(user.getId()));
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<?> unenroll(
            @PathVariable Long courseId,
            Authentication auth) {
        try {
            User user = getUser(auth);
            enrollmentService.unenrollStudent(user.getId(), courseId);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Unenrolled successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/{courseId}/progress")
    public ResponseEntity<?> updateProgress(
            @PathVariable Long courseId,
            @RequestBody Map<String, Double> body,
            Authentication auth) {
        try {
            User user = getUser(auth);
            return ResponseEntity.ok(
                    enrollmentService.updateProgress(
                            user.getId(), courseId, body.get("progress")));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @GetMapping("/course/{courseId}/students")
    public ResponseEntity<?> getCourseStudents(@PathVariable Long courseId) {
        return ResponseEntity.ok(
                enrollmentService.getCourseStudents(courseId));
    }

    private User getUser(Authentication auth) {
        return userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}

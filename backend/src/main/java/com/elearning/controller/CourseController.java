package com.elearning.controller;

import com.elearning.dto.ApiResponse;
import com.elearning.dto.CourseDto;
import com.elearning.model.User;
import com.elearning.repository.UserRepository;
import com.elearning.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<CourseDto>> getAllCourses() {
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(courseService.getCourseById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<CourseDto>> searchCourses(
            @RequestParam String q) {
        return ResponseEntity.ok(courseService.searchCourses(q));
    }

    @PostMapping
    public ResponseEntity<?> createCourse(
            @RequestBody CourseDto dto,
            Authentication auth) {
        try {
            User teacher = getUser(auth);
            return ResponseEntity.ok(
                    courseService.createCourse(dto, teacher.getId()));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseDto dto) {
        try {
            return ResponseEntity.ok(courseService.updateCourse(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return ResponseEntity.ok(new ApiResponse(true, "Course deleted"));
    }

    @GetMapping("/teacher")
    public ResponseEntity<List<CourseDto>> getMyCourses(Authentication auth) {
        User teacher = getUser(auth);
        return ResponseEntity.ok(
                courseService.getCoursesByTeacher(teacher.getId()));
    }

    private User getUser(Authentication auth) {
        return userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}

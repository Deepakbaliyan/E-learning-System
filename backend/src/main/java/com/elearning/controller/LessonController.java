package com.elearning.controller;

import com.elearning.dto.ApiResponse;
import com.elearning.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/courses/{courseId}/lessons")
@RequiredArgsConstructor
public class LessonController {

    private final LessonService lessonService;

    @GetMapping
    public ResponseEntity<?> getLessons(@PathVariable Long courseId) {
        return ResponseEntity.ok(lessonService.getCourseLessons(courseId));
    }

    @PostMapping
    public ResponseEntity<?> createLesson(
            @PathVariable Long courseId,
            @RequestBody Map<String, Object> body) {
        try {
            return ResponseEntity.ok(
                    lessonService.createLesson(courseId, body));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}

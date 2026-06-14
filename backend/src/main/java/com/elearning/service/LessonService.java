package com.elearning.service;

import com.elearning.model.Course;
import com.elearning.model.Lesson;
import com.elearning.repository.CourseRepository;
import com.elearning.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    public Map<String, Object> createLesson(Long courseId, Map<String, Object> body) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Lesson lesson = Lesson.builder()
                .title((String) body.get("title"))
                .content((String) body.get("content"))
                .videoUrl((String) body.get("videoUrl"))
                .orderIndex(body.get("orderIndex") != null
                        ? Integer.valueOf(body.get("orderIndex").toString()) : 0)
                .course(course)
                .build();

        lesson = lessonRepository.save(lesson);

        Map<String, Object> result = new HashMap<>();
        result.put("id", lesson.getId());
        result.put("title", lesson.getTitle());
        result.put("content", lesson.getContent());
        result.put("videoUrl", lesson.getVideoUrl());
        result.put("orderIndex", lesson.getOrderIndex());
        return result;
    }

    public List<Map<String, Object>> getCourseLessons(Long courseId) {
        return lessonRepository.findByCourseIdOrderByOrderIndex(courseId).stream()
                .map(l -> {
                    Map<String, Object> map = new HashMap<>();
                    map.put("id", l.getId());
                    map.put("title", l.getTitle());
                    map.put("content", l.getContent());
                    map.put("videoUrl", l.getVideoUrl());
                    map.put("orderIndex", l.getOrderIndex());
                    return map;
                }).toList();
    }
}

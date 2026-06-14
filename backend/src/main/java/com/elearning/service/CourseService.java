package com.elearning.service;

import com.elearning.dto.CourseDto;
import com.elearning.model.Course;
import com.elearning.model.User;
import com.elearning.repository.CourseRepository;
import com.elearning.repository.EnrollmentRepository;
import com.elearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CourseDto createCourse(CourseDto dto, Long teacherId) {
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Course course = Course.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .category(dto.getCategory())
                .imageUrl(dto.getImageUrl())
                .difficulty(dto.getDifficulty())
                .teacher(teacher)
                .build();

        course = courseRepository.save(course);
        return toDto(course);
    }

    public List<CourseDto> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CourseDto getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return toDto(course);
    }

    public List<CourseDto> getCoursesByTeacher(Long teacherId) {
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));
        return courseRepository.findByTeacher(teacher).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public List<CourseDto> searchCourses(String query) {
        return courseRepository.findByTitleContainingIgnoreCase(query).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public CourseDto updateCourse(Long id, CourseDto dto) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        if (dto.getTitle() != null) course.setTitle(dto.getTitle());
        if (dto.getDescription() != null) course.setDescription(dto.getDescription());
        if (dto.getCategory() != null) course.setCategory(dto.getCategory());
        if (dto.getImageUrl() != null) course.setImageUrl(dto.getImageUrl());
        if (dto.getDifficulty() != null) course.setDifficulty(dto.getDifficulty());

        course = courseRepository.save(course);
        return toDto(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    private CourseDto toDto(Course course) {
        CourseDto dto = new CourseDto();
        dto.setId(course.getId());
        dto.setTitle(course.getTitle());
        dto.setDescription(course.getDescription());
        dto.setCategory(course.getCategory());
        dto.setImageUrl(course.getImageUrl());
        dto.setDifficulty(course.getDifficulty());
        dto.setTeacherName(course.getTeacher().getFullName());
        dto.setTeacherId(course.getTeacher().getId());
        dto.setCreatedAt(course.getCreatedAt());
        dto.setStudentCount(enrollmentRepository.countByCourseId(course.getId()));
        return dto;
    }
}

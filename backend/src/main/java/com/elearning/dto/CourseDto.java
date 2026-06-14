package com.elearning.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class CourseDto {
    private Long id;
    private String title;
    private String description;
    private String category;
    private String imageUrl;
    private String difficulty;
    private String teacherName;
    private Long teacherId;
    private LocalDateTime createdAt;
    private long studentCount;
}

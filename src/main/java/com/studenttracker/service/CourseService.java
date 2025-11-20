package com.studenttracker.service;

import com.studenttracker.dto.CourseDTO;

import java.util.Set;

public interface CourseService {
    CourseDTO createCourse(CourseDTO dto);
    CourseDTO getCourseById(Long id);
    Set<CourseDTO> getAllCourses();
    CourseDTO updateCourse(Long id, CourseDTO dto);
    void deleteCourse(Long id);
}

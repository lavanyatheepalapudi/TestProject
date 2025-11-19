package com.studenttracker.service;

import com.studenttracker.dto.CourseDTO;
import com.studenttracker.entity.CourseEntity;
import com.studenttracker.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public CourseDTO createCourse(CourseDTO dto) {
        CourseEntity entity = new CourseEntity();
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());

        CourseEntity saved = courseRepository.save(entity);

        CourseDTO result = new CourseDTO();
        result.setId(saved.getId());
        result.setName(saved.getName());
        result.setDescription(saved.getDescription());

        return result;
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        CourseEntity entity = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        CourseDTO dto = new CourseDTO();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setDescription(entity.getDescription());

        return dto;
    }

    @Override
    public Set<CourseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream()
                .map(entity -> {
                    CourseDTO dto = new CourseDTO();
                    dto.setId(entity.getId());
                    dto.setName(entity.getName());
                    dto.setDescription(entity.getDescription());
                    return dto;
                })
                .collect(Collectors.toSet());
    }

    @Override
    public CourseDTO updateCourse(Long id, CourseDTO dto) {
        CourseEntity entity = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());

        CourseEntity updated = courseRepository.save(entity);

        CourseDTO result = new CourseDTO();
        result.setId(updated.getId());
        result.setName(updated.getName());
        result.setDescription(updated.getDescription());

        return result;
    }

    @Override
    public void deleteCourse(Long id) {
        CourseEntity entity = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courseRepository.delete(entity);
    }
}

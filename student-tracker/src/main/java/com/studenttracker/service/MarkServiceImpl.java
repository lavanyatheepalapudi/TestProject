package com.studenttracker.service;

import com.studenttracker.dto.MarkDTO;
import com.studenttracker.entity.MarkEntity;
import com.studenttracker.entity.StudentEntity;
import com.studenttracker.entity.CourseEntity;
import com.studenttracker.repository.MarkRepository;
import com.studenttracker.repository.StudentRepository;
import com.studenttracker.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class MarkServiceImpl implements MarkService {

    private final MarkRepository markRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public MarkServiceImpl(MarkRepository markRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.markRepository = markRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public MarkDTO createMark(MarkDTO dto) {
        MarkEntity entity = new MarkEntity();

        StudentEntity student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        entity.setStudent(student);
        entity.setCourse(course);
        entity.setMarks(dto.getMarks());

        MarkEntity saved = markRepository.save(entity);

        MarkDTO result = new MarkDTO();
        result.setId(saved.getId());
        result.setStudentId(saved.getStudent().getId());
        result.setCourseId(saved.getCourse().getId());
        result.setMarks(saved.getMarks());

        return result;
    }

    @Override
    public MarkDTO getMarkById(Long id) {
        MarkEntity entity = markRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mark not found"));

        MarkDTO dto = new MarkDTO();
        dto.setId(entity.getId());
        dto.setStudentId(entity.getStudent().getId());
        dto.setCourseId(entity.getCourse().getId());
        dto.setMarks(entity.getMarks());

        return dto;
    }

    @Override
    public Set<MarkDTO> getAllMarks() {
        return markRepository.findAll()
                .stream()
                .map(entity -> {
                    MarkDTO dto = new MarkDTO();
                    dto.setId(entity.getId());
                    dto.setStudentId(entity.getStudent().getId());
                    dto.setCourseId(entity.getCourse().getId());
                    dto.setMarks(entity.getMarks());
                    return dto;
                })
                .collect(Collectors.toSet());
    }

    @Override
    public MarkDTO updateMark(Long id, MarkDTO dto) {
        MarkEntity entity = markRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mark not found"));

        StudentEntity student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        CourseEntity course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        entity.setStudent(student);
        entity.setCourse(course);
        entity.setMarks(dto.getMarks());

        MarkEntity updated = markRepository.save(entity);

        MarkDTO result = new MarkDTO();
        result.setId(updated.getId());
        result.setStudentId(updated.getStudent().getId());
        result.setCourseId(updated.getCourse().getId());
        result.setMarks(updated.getMarks());

        return result;
    }

    @Override
    public void deleteMark(Long id) {
        MarkEntity entity = markRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mark not found"));
        markRepository.delete(entity);
    }
}

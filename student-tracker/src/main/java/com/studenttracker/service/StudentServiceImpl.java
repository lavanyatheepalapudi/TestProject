package com.studenttracker.service;

import com.studenttracker.dto.StudentDTO;
import com.studenttracker.entity.StudentEntity;
import com.studenttracker.repository.StudentRepository;
import com.studenttracker.service.StudentService;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepo;

    public StudentServiceImpl(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    private StudentDTO convertToDTO(StudentEntity s) {
        StudentDTO dto = new StudentDTO();
        dto.setId(s.getId());
        dto.setName(s.getName());
        dto.setEmail(s.getEmail());
        return dto;
    }

    private StudentEntity convertToEntity(StudentDTO dto) {
        StudentEntity e = new StudentEntity();
        e.setId(dto.getId());
        e.setName(dto.getName());
        e.setEmail(dto.getEmail());
        return e;
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return studentRepo.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void saveStudent(StudentDTO dto) {
        studentRepo.save(convertToEntity(dto));
    }

    @Override
    public StudentDTO getStudentById(Long id) {
        return studentRepo.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    @Override
    public void updateStudent(Long id, StudentDTO dto) {
        StudentEntity existing = studentRepo.findById(id).orElse(null);

        if (existing != null) {
            existing.setName(dto.getName());
            existing.setEmail(dto.getEmail());
            studentRepo.save(existing);
        }
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepo.deleteById(id);
    }
}

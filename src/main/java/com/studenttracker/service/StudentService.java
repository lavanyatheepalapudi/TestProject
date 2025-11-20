package com.studenttracker.service;

import com.studenttracker.dto.StudentDTO;
import java.util.List;

public interface StudentService {

    List<StudentDTO> getAllStudents();

    void saveStudent(StudentDTO dto);

    StudentDTO getStudentById(Long id);

    void updateStudent(Long id, StudentDTO dto);

    void deleteStudent(Long id);
}

package com.studenttracker.service;

import com.studenttracker.dto.MarkDTO;

import java.util.Set;

public interface MarkService {
    MarkDTO createMark(MarkDTO dto);
    MarkDTO getMarkById(Long id);
    Set<MarkDTO> getAllMarks();
    MarkDTO updateMark(Long id, MarkDTO dto);
    void deleteMark(Long id);
}

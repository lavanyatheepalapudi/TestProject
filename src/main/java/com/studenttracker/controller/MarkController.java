package com.studenttracker.controller;

import com.studenttracker.dto.MarkDTO;
import com.studenttracker.service.MarkService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/marks")
public class MarkController {

    private final MarkService markService;

    public MarkController(MarkService markService) {
        this.markService = markService;
    }

    @PostMapping
    public MarkDTO createMark(@RequestBody MarkDTO dto) {
        return markService.createMark(dto);
    }

    @GetMapping("/{id}")
    public MarkDTO getMark(@PathVariable Long id) {
        return markService.getMarkById(id);
    }

    @GetMapping
    public Set<MarkDTO> getAllMarks() {
        return markService.getAllMarks();
    }

    @PutMapping("/{id}")
    public MarkDTO updateMark(@PathVariable Long id, @RequestBody MarkDTO dto) {
        return markService.updateMark(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteMark(@PathVariable Long id) {
        markService.deleteMark(id);
    }
}

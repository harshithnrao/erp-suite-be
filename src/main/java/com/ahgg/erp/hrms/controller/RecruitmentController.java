package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.RecruitmentDto;
import com.ahgg.erp.hrms.service.RecruitmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recruitments")
@CrossOrigin("*")
public class RecruitmentController {

    @Autowired
    private RecruitmentService recruitmentService;

    @PostMapping
    public ResponseEntity<RecruitmentDto> createRecruitment(@RequestBody RecruitmentDto recruitmentDto) {
        return recruitmentService.createRecruitment(recruitmentDto);
    }

    @GetMapping
    public ResponseEntity<List<RecruitmentDto>> readAllRecruitments() {
        return recruitmentService.readAllRecruitments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RecruitmentDto> readRecruitment(@PathVariable Long id) {
        return recruitmentService.readRecruitment(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RecruitmentDto> updateRecruitment(
            @PathVariable Long id, @RequestBody RecruitmentDto recruitmentDto) {
        return recruitmentService.updateRecruitment(id, recruitmentDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RecruitmentDto> softDeleteRecruitment(@PathVariable Long id) {
        return recruitmentService.softDeleteRecruitment(id);
    }
}

package com.ahgg.erp.scm.controller;

import com.ahgg.erp.scm.dto.RateSheetDto;
import com.ahgg.erp.scm.service.RateSheetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rate-sheets")
@CrossOrigin("*")
public class RateSheetController {

    @Autowired
    private RateSheetService rateSheetService;

    @PostMapping
    public ResponseEntity<RateSheetDto> createRateSheet(@RequestBody RateSheetDto dto) {
        return rateSheetService.createRateSheet(dto);
    }

    @GetMapping
    public ResponseEntity<List<RateSheetDto>> getAllRateSheets() {
        return rateSheetService.readAllRateSheets();
    }

    @GetMapping("/{id}")
    public ResponseEntity<RateSheetDto> getRateSheetById(@PathVariable Long id) {
        return rateSheetService.readRateSheet(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<RateSheetDto> updateRateSheet(
            @PathVariable Long id, @RequestBody RateSheetDto dto) {
        return rateSheetService.updateRateSheet(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RateSheetDto> softDeleteRateSheet(@PathVariable Long id) {
        return rateSheetService.softDeleteRateSheet(id);
    }
}

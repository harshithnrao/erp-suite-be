package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.DocumentDto;
import com.ahgg.erp.hrms.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/documents")
@CrossOrigin("*")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DocumentDto> createDocument(@RequestParam("file") MultipartFile file, @RequestParam("data") String documentData) {
        return documentService.createDocument(file, documentData);
    }


    @GetMapping
    public ResponseEntity<List<DocumentDto>> readAllDocuments() {
        return documentService.readAllDocuments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentDto> readDocument(@PathVariable Long id) {
        return documentService.readDocument(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DocumentDto> updateDocument(
            @PathVariable Long id, @RequestBody DocumentDto documentDto) {
        return documentService.updateDocument(id, documentDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<DocumentDto> softDeleteDocument(@PathVariable Long id) {
        return documentService.softDeleteDocument(id);
    }


}

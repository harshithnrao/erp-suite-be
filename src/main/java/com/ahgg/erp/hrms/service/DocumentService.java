package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.DocumentDao;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dto.DocumentDto;
import com.ahgg.erp.hrms.model.Document;
import com.ahgg.erp.hrms.model.Employee;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DocumentService {

    @Autowired
    private DocumentDao documentDao;

    @Autowired
    private EmployeeDao employeeDao;

    public ResponseEntity<DocumentDto> createDocument(MultipartFile file, String documentData) {
        System.out.println("Hit Document upload");
        Document document = new Document();

        try {
            System.out.println("Description: " + documentData);
            System.out.println("File: " + file.getOriginalFilename());

            ObjectMapper objectMapper = new ObjectMapper();
            objectMapper.registerModule(new JavaTimeModule());
            DocumentDto documentDto = objectMapper.readValue(documentData, DocumentDto.class);

            if (documentDao.existsByDocumentNumber(documentDto.getDocumentNumber())){
                System.out.println("Document already found : "+documentDto.getDocumentNumber());
                return ResponseEntity.status(HttpStatus.CONFLICT).build();
            }

            String uploadDirectory = "src/main/resources/static/documents";
            File uploadDir = new File(uploadDirectory);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            String originalFilename = file.getOriginalFilename();
            Path filePath = Paths.get(uploadDirectory, originalFilename);
            Files.write(filePath, file.getBytes());

            String relativeFilePath = originalFilename;
            document.setFilePath(relativeFilePath.replace("\\", "/"));

            String originalExtension=file.getContentType();
            document.setDocumentType(originalExtension);

            try {
                Employee employee = employeeDao.findByIdAndDeletedAtIsNull(documentDto.getEmployeeId())
                        .orElseThrow(RuntimeException::new);
                document.setEmployee(employee);
            } catch (Exception e) {
                System.out.println("Employee not found or soft deleted: " + documentDto.getEmployeeId());
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
            BeanUtils.copyProperties(documentDto, document, "id", "employee","filePath","documentType");
            Document createdDocument = documentDao.save(document);
            System.out.println("Created Document : " + createdDocument);

            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdDocument));
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        } catch (RuntimeException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<List<DocumentDto>> readAllDocuments() {
        List<Document> documents = documentDao.findByDeletedAtIsNull();
        List<DocumentDto> dtos = documents.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<DocumentDto> readDocument(Long id) {
        try {
            Document document = documentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(document));
        } catch (RuntimeException e) {
            System.out.println("Document not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<DocumentDto> updateDocument(Long id, DocumentDto dto) {
        try {
            Document document = documentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, document, "id", "createdBy", "createdAt", "employee");
            Document updatedDocument = documentDao.save(document);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedDocument));
        } catch (RuntimeException e) {
            System.out.println("Document not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<DocumentDto> softDeleteDocument(Long id) {
        try {
            Document document = documentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            document.setDeletedAt(LocalDateTime.now());
            Document deletedDocument = documentDao.save(document);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedDocument));
        } catch (RuntimeException e) {
            System.out.println("Document not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private DocumentDto convertToDto(Document document) {
        DocumentDto dto = new DocumentDto();
        dto.setId(document.getId());
        dto.setEmployeeId(document.getEmployee().getId());
        dto.setDocumentType(document.getDocumentType());
        dto.setDocumentNumber(document.getDocumentNumber());
        dto.setIssueDate(document.getIssueDate());
        dto.setExpiryDate(document.getExpiryDate());
        dto.setFilePath(document.getFilePath());
        dto.setDescription(document.getDescription());
        dto.setValidFrom(document.getValidFrom());
        dto.setValidTill(document.getValidTill());
        dto.setCreatedAt(document.getCreatedAt());
        dto.setUpdatedAt(document.getUpdatedAt());
        dto.setCreatedBy(document.getCreatedBy());
        dto.setModifiedBy(document.getModifiedBy());
        dto.setDeletedAt(document.getDeletedAt());
        dto.setVersion(document.getVersion());
        return dto;
    }

    public List<Document> getAllDocumentsByEmpId(Long id) {
        return documentDao.findByEmployeeIdAndDeletedAtIsNull(id);
    }
}

package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.ContractAdditionalDetailDao;
import com.ahgg.erp.crm.dao.ContractDao;
import com.ahgg.erp.crm.dto.ContractAdditionalDetailDto;
import com.ahgg.erp.crm.model.Contract;
import com.ahgg.erp.crm.model.ContractAddtionalDetail;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContractAdditionalDetailService {

    @Autowired
    private ContractAdditionalDetailDao contractAdditionalDetailDao;

    @Autowired
    private ContractDao contractDao;

    public ResponseEntity<ContractAdditionalDetailDto> createContractAdditionalDetails(ContractAdditionalDetailDto dto) {
        ContractAddtionalDetail additionalDetails = new ContractAddtionalDetail();
        try {
            Contract contract = contractDao.findByIdAndDeletedAtIsNull(dto.getContractId()).orElseThrow(RuntimeException::new);
            additionalDetails.setContract(contract);
        } catch (Exception e) {
            System.out.println("Contract not found or soft deleted: " + dto.getContractId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, additionalDetails, "id", "contract");
        ContractAddtionalDetail createdAdditionalDetails = contractAdditionalDetailDao.save(additionalDetails);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdAdditionalDetails));
    }

    public ResponseEntity<List<ContractAdditionalDetailDto>> readAllContractAdditionalDetails() {
        List<ContractAddtionalDetail> additionalDetailsList = contractAdditionalDetailDao.findByDeletedAtIsNull();
        List<ContractAdditionalDetailDto> dtos = additionalDetailsList.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<ContractAdditionalDetailDto> readContractAdditionalDetails(Long id) {
        try {
            ContractAddtionalDetail additionalDetails = contractAdditionalDetailDao.findByIdAndDeletedAtIsNull(id).orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(additionalDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ContractAdditionalDetailDto> updateContractAdditionalDetails(Long id, ContractAdditionalDetailDto dto) {
        try {
            ContractAddtionalDetail additionalDetails = contractAdditionalDetailDao.findByIdAndDeletedAtIsNull(id).orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, additionalDetails, "id", "createdBy", "createdAt", "contract");
            ContractAddtionalDetail updatedAdditionalDetails = contractAdditionalDetailDao.save(additionalDetails);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedAdditionalDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<ContractAdditionalDetailDto> softDeleteContractAdditionalDetails(Long id) {
        try {
            ContractAddtionalDetail additionalDetails = contractAdditionalDetailDao.findByIdAndDeletedAtIsNull(id).orElseThrow(RuntimeException::new);
            additionalDetails.setDeletedAt(LocalDateTime.now());
            ContractAddtionalDetail deletedAdditionalDetails = contractAdditionalDetailDao.save(additionalDetails);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedAdditionalDetails));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ContractAdditionalDetailDto convertToDto(ContractAddtionalDetail additionalDetails) {
        ContractAdditionalDetailDto dto = new ContractAdditionalDetailDto();
        dto.setId(additionalDetails.getId());
        dto.setContractId(additionalDetails.getContract().getId());
        dto.setContractTitle(additionalDetails.getContract().getTitle());
        dto.setTerms(additionalDetails.getTerms());
        dto.setStartDate(additionalDetails.getStartDate());
        dto.setEndDate(additionalDetails.getEndDate());
        dto.setValidFrom(additionalDetails.getValidFrom());
        dto.setValidTill(additionalDetails.getValidTill());
        dto.setCreatedAt(additionalDetails.getCreatedAt());
        dto.setUpdatedAt(additionalDetails.getUpdatedAt());
        dto.setCreatedBy(additionalDetails.getCreatedBy());
        dto.setModifiedBy(additionalDetails.getModifiedBy());
        dto.setDeletedAt(additionalDetails.getDeletedAt());
        dto.setVersion(additionalDetails.getVersion());
        return dto;
    }

    public List<ContractAddtionalDetail> getAllCADsByContractId(Long id) {
        return contractAdditionalDetailDao.findByContractIdAndDeletedAtIsNull(id);
    }
}

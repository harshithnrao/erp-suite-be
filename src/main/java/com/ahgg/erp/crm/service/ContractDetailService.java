package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.ContractDao;
import com.ahgg.erp.crm.dao.ContractDetailDao;
import com.ahgg.erp.crm.dto.ContractDetailDto;
import com.ahgg.erp.crm.model.Contract;
import com.ahgg.erp.crm.model.ContractDetail;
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
public class ContractDetailService {

    @Autowired
    private ContractDetailDao contractDetailDao;

    @Autowired
    private ContractDao contractDao;

    public ResponseEntity<ContractDetailDto> createContractDetail(ContractDetailDto dto) {
        ContractDetail contractDetail = new ContractDetail();
        try {
            Contract contract = contractDao.findByIdAndDeletedAtIsNull(dto.getContractId())
                    .orElseThrow(RuntimeException::new);
            contractDetail.setContract(contract);
        } catch (Exception e) {
            System.out.println("Contract not found or soft deleted: " + dto.getContractId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, contractDetail, "id", "contract");
        ContractDetail createdContractDetail = contractDetailDao.save(contractDetail);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdContractDetail));
    }

    public ResponseEntity<List<ContractDetailDto>> readAllContractDetails() {
        List<ContractDetail> contractDetails = contractDetailDao.findByDeletedAtIsNull();
        List<ContractDetailDto> dtos = contractDetails.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<ContractDetailDto> readContractDetail(Long id) {
        try {
            ContractDetail contractDetail = contractDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(contractDetail));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ContractDetailDto> updateContractDetail(Long id, ContractDetailDto dto) {
        try {
            ContractDetail contractDetail = contractDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, contractDetail, "id", "createdBy", "createdAt", "contract");
            ContractDetail updatedContractDetail = contractDetailDao.save(contractDetail);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedContractDetail));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<ContractDetailDto> softDeleteContractDetail(Long id) {
        try {
            ContractDetail contractDetail = contractDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            contractDetail.setDeletedAt(LocalDateTime.now());
            ContractDetail deletedContractDetail = contractDetailDao.save(contractDetail);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedContractDetail));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ContractDetailDto convertToDto(ContractDetail contractDetail) {
        ContractDetailDto dto = new ContractDetailDto();
        dto.setId(contractDetail.getId());
        dto.setContractId(contractDetail.getContract().getId());
        dto.setContractTitle(contractDetail.getContract().getTitle());
        dto.setAdditionalDataKey(contractDetail.getAdditionalDataKey());
        dto.setAdditionalDataValue(contractDetail.getAdditionalDataValue());
        dto.setValidFrom(contractDetail.getValidFrom());
        dto.setValidTill(contractDetail.getValidTill());
        dto.setCreatedAt(contractDetail.getCreatedAt());
        dto.setUpdatedAt(contractDetail.getUpdatedAt());
        dto.setCreatedBy(contractDetail.getCreatedBy());
        dto.setModifiedBy(contractDetail.getModifiedBy());
        dto.setDeletedAt(contractDetail.getDeletedAt());
        dto.setVersion(contractDetail.getVersion());
        return dto;
    }

    public List<ContractDetail> getAllCDsByContractId(Long id) {
        return contractDetailDao.findByContractIdAndDeletedAtIsNull(id);
    }
}

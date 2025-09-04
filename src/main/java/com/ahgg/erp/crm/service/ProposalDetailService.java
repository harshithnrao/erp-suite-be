package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.ProposalDao;
import com.ahgg.erp.crm.dao.ProposalDetailDao;
import com.ahgg.erp.crm.dto.ProposalDetailDto;
import com.ahgg.erp.crm.model.Proposal;
import com.ahgg.erp.crm.model.ProposalDetail;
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
public class ProposalDetailService {

    @Autowired
    private ProposalDetailDao proposalDetailDao;

    @Autowired
    private ProposalDao proposalDao;

    public ResponseEntity<ProposalDetailDto> createProposalDetail(ProposalDetailDto proposalDetailDto) {
        ProposalDetail proposalDetail = new ProposalDetail();
        try {
            Proposal proposal = proposalDao.findByIdAndDeletedAtIsNull(proposalDetailDto.getProposalId())
                    .orElseThrow(RuntimeException::new);
            proposalDetail.setProposal(proposal);
        } catch (RuntimeException e) {
            System.out.println("Proposal not found or soft deleted: " + proposalDetailDto.getProposalId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        BeanUtils.copyProperties(proposalDetailDto, proposalDetail, "id", "proposal");
        proposalDetailDao.save(proposalDetail);
        System.out.println("Created ProposalDetail: " + proposalDetail);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(proposalDetail));
    }

    public ResponseEntity<List<ProposalDetailDto>> readAllProposalDetails() {
        List<ProposalDetailDto> proposalDetails = proposalDetailDao.findByDeletedAtIsNull()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        System.out.println("ListOfProposalDetails: " + proposalDetails);
        return ResponseEntity.status(HttpStatus.OK).body(proposalDetails);
    }

    public ResponseEntity<ProposalDetailDto> readProposalDetail(Long id) {
        try {
            ProposalDetail proposalDetail = proposalDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Proposal Details: " + proposalDetail);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(proposalDetail));
        } catch (RuntimeException e) {
            System.out.println("ProposalDetail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ProposalDetailDto> updateProposalDetail(Long id, ProposalDetailDto proposalDetailDto) {
        try {
            ProposalDetail existingProposalDetail = proposalDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(proposalDetailDto, existingProposalDetail, "id", "createdAt", "createdBy", "proposal");
            ProposalDetail updatedProposalDetail = proposalDetailDao.save(existingProposalDetail);
            System.out.println("Updated ProposalDetail: " + updatedProposalDetail);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedProposalDetail));
        } catch (RuntimeException e) {
            System.out.println("ProposalDetail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<ProposalDetailDto> softDeleteProposalDetail(Long id) {
        try {
            ProposalDetail proposalDetail = proposalDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            proposalDetail.setDeletedAt(LocalDateTime.now());
            proposalDetailDao.save(proposalDetail);
            ProposalDetailDto proposalDetailDto = convertToDto(proposalDetail);
            System.out.println("Deleted ProposalDetail: " + proposalDetailDto);
            return ResponseEntity.status(HttpStatus.OK).body(proposalDetailDto);
        } catch (RuntimeException e) {
            System.out.println("ProposalDetail Not Found With Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ProposalDetailDto convertToDto(ProposalDetail proposalDetail) {
        ProposalDetailDto dto = new ProposalDetailDto();
        dto.setId(proposalDetail.getId());
        dto.setProposalId(proposalDetail.getProposal().getId());
        dto.setProposalText(proposalDetail.getProposal().getText());
        dto.setAdditionalDataKey(proposalDetail.getAdditionalDataKey());
        dto.setAdditionalDataValue(proposalDetail.getAdditionalDataValue());
        dto.setValidFrom(proposalDetail.getValidFrom());
        dto.setValidTill(proposalDetail.getValidTill());
        dto.setCreatedAt(proposalDetail.getCreatedAt());
        dto.setUpdatedAt(proposalDetail.getUpdatedAt());
        dto.setCreatedBy(proposalDetail.getCreatedBy());
        dto.setModifiedBy(proposalDetail.getModifiedBy());
        dto.setDeletedAt(proposalDetail.getDeletedAt());
        dto.setVersion(proposalDetail.getVersion());
        return dto;
    }

    public List<ProposalDetail> getPDsByPIds(Long id) {
        return proposalDetailDao.findByProposalIdAndDeletedAtIsNull(id);
    }
}

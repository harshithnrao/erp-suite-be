package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.ProposalDao;
import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.crm.dto.ProposalDto;
import com.ahgg.erp.crm.model.Customer;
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
public class ProposalService {

    @Autowired
    private ProposalDao proposalDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private ProposalDetailService proposalDetailService;

    public ResponseEntity<ProposalDto> createProposal(ProposalDto dto) {
        Proposal proposal = new Proposal();
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(dto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            proposal.setCustomer(customer);
        } catch (RuntimeException e) {
            System.out.println("Customer not found or soft deleted: " + dto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, proposal, "id", "customer");
        Proposal createdProposal = proposalDao.save(proposal);
        System.out.println("Created Proposal: " + createdProposal);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(proposal));
    }

    public ResponseEntity<List<ProposalDto>> readAllProposals() {
        List<Proposal> proposals = proposalDao.findByDeletedAtIsNull();
        List<ProposalDto> dtos = proposals.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("List of Proposals: " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<ProposalDto> readProposal(Long id) {
        try {
            Proposal proposal = proposalDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Proposal: " + proposal);
            ProposalDto dto = convertToDto(proposal);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("Proposal not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ProposalDto> updateProposal(Long id, ProposalDto dto) {
        try {
            Proposal proposal = proposalDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, proposal, "id", "createdBy", "createdAt");
            Proposal updatedProposal = proposalDao.save(proposal);
            System.out.println("Updated Proposal: " + updatedProposal);
            ProposalDto updatedDto = convertToDto(updatedProposal);
            return ResponseEntity.status(HttpStatus.OK).body(updatedDto);
        } catch (RuntimeException e) {
            System.out.println("Proposal not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    public Long getCountOfAllProposals() {
        return proposalDao.countAllProposals();
    }


    @Transactional
    public ResponseEntity<ProposalDto> softDeleteProposal(Long id) {
        try {
            Proposal proposal = proposalDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            proposal.setDeletedAt(LocalDateTime.now());
            Proposal deletedProposal = proposalDao.save(proposal);
            ProposalDto dto = convertToDto(deletedProposal);

            List<ProposalDetail>proposalDetails=proposalDetailService.getPDsByPIds(id);
            proposalDetails.forEach(proposalDetail -> proposalDetailService.softDeleteProposalDetail(proposalDetail.getId()));

            System.out.println("Deleted Proposal: " + deletedProposal);
            return ResponseEntity.status(HttpStatus.OK).body(dto);
        } catch (RuntimeException e) {
            System.out.println("Proposal not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ProposalDto convertToDto(Proposal proposal) {
        ProposalDto dto = new ProposalDto();
        dto.setId(proposal.getId());
        dto.setText(proposal.getText());
        dto.setCustomerId(proposal.getCustomer().getId());
        dto.setCustomerName(proposal.getCustomer().getName());
        dto.setTotalAmount(proposal.getTotalAmount());
        dto.setProposalDate(proposal.getProposalDate());
        dto.setStatus(proposal.getStatus());
        dto.setDetails(proposal.getDetails());
        dto.setValidFrom(proposal.getValidFrom());
        dto.setValidTill(proposal.getValidTill());
        dto.setCreatedAt(proposal.getCreatedAt());
        dto.setUpdatedAt(proposal.getUpdatedAt());
        dto.setCreatedBy(proposal.getCreatedBy());
        dto.setModifiedBy(proposal.getModifiedBy());
        dto.setDeletedAt(proposal.getDeletedAt());
        dto.setVersion(proposal.getVersion());
        return dto;
    }

    public List<Proposal> getAllProposalsByCustomerId(Long id) {
        return proposalDao.findByCustomerIdAndDeletedAtIsNull(id);
    }
}

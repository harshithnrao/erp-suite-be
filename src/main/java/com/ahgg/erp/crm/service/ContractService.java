package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.ContractDao;
import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.crm.dto.ContractDto;
import com.ahgg.erp.crm.model.Contract;
import com.ahgg.erp.crm.model.ContractAddtionalDetail;
import com.ahgg.erp.crm.model.ContractDetail;
import com.ahgg.erp.crm.model.Customer;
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
public class ContractService {

    @Autowired
    private ContractDao contractDao;

    @Autowired
    private CustomerDao customerDao;

    @Autowired
    private ContractDetailService contractDetailService;

    @Autowired
    private ContractAdditionalDetailService contractAdditionalDetailService;

    public ResponseEntity<ContractDto> createContract(ContractDto dto) {
        Contract contract = new Contract();
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(dto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            contract.setCustomer(customer);
        } catch (RuntimeException e) {
            System.out.println("Customer not found: " + dto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, contract, "id", "customer");
        Contract createdContract = contractDao.save(contract);
        System.out.println("Created Contract: " + createdContract);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdContract));
    }

    public ResponseEntity<List<ContractDto>> readAllContracts() {
        List<Contract> contracts = contractDao.findByDeletedAtIsNull();
        List<ContractDto> dtos = contracts.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("List of Contracts: " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<ContractDto> readContract(Long id) {
        try {
            Contract contract = contractDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Contract: " + contract);
            ContractDto contractDto = convertToDto(contract);
            return ResponseEntity.status(HttpStatus.OK).body(contractDto);
        } catch (RuntimeException e) {
            System.out.println("Contract not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<ContractDto> updateContract(Long id, ContractDto dto) {
        try {
            Contract contract = contractDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, contract, "id", "createdBy", "createdAt", "customer");
            Contract updatedContract = contractDao.save(contract);
            System.out.println("Updated Contract: " + updatedContract);
            ContractDto contractDto = convertToDto(updatedContract);
            return ResponseEntity.status(HttpStatus.OK).body(contractDto);
        } catch (RuntimeException e) {
            System.out.println("Contract not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<ContractDto> softDeleteContract(Long id) {
        try {
            Contract contract = contractDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            contract.setDeletedAt(LocalDateTime.now());
            Contract deletedContract = contractDao.save(contract);
            System.out.println("Deleted Contract: " + deletedContract);

            List<ContractDetail> contractDetails = contractDetailService.getAllCDsByContractId(id);
            contractDetails.forEach(contractDetail -> contractDetailService.softDeleteContractDetail(contractDetail.getId()));

            List<ContractAddtionalDetail> contractAddtionalDetails=contractAdditionalDetailService.getAllCADsByContractId(id);
            contractAddtionalDetails.forEach(contractAddtionalDetail -> contractAdditionalDetailService.softDeleteContractAdditionalDetails(contractAddtionalDetail.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedContract));
        } catch (RuntimeException e) {
            System.out.println("Contract not found for Id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private ContractDto convertToDto(Contract contract) {
        ContractDto dto = new ContractDto();
        dto.setId(contract.getId());
        dto.setCustomerId(contract.getCustomer().getId());
        dto.setCustomerName(contract.getCustomer().getName());
        dto.setTitle(contract.getTitle());
        dto.setTotalAmount(contract.getTotalAmount());
        dto.setContractDate(contract.getContractDate());
        dto.setStatus(contract.getStatus());
        dto.setDetails(contract.getDetails());
        dto.setValidFrom(contract.getValidFrom());
        dto.setValidTill(contract.getValidTill());
        dto.setCreatedAt(contract.getCreatedAt());
        dto.setUpdatedAt(contract.getUpdatedAt());
        dto.setCreatedBy(contract.getCreatedBy());
        dto.setModifiedBy(contract.getModifiedBy());
        dto.setDeletedAt(contract.getDeletedAt());
        dto.setVersion(contract.getVersion());
        return dto;
    }

    public List<Contract> getAllContractsByCustomerId(Long id) {
        return contractDao.findByCustomerIdAndDeletedAtIsNull(id);
    }
    public Long getCountOfAllContracts() {
        return contractDao.countAllContracts();
    }

}

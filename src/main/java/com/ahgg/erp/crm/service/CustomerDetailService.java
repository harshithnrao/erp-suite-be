package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.crm.dao.CustomerDetailDao;
import com.ahgg.erp.crm.dto.CustomerDetailDto;
import com.ahgg.erp.crm.model.Customer;
import com.ahgg.erp.crm.model.CustomerDetail;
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
public class CustomerDetailService {

    @Autowired
    CustomerDetailDao customerDetailDao;

    @Autowired
    CustomerDao customerDao;

    public ResponseEntity<CustomerDetailDto> createCustomerDetail(CustomerDetailDto customerDetailDto) {
        CustomerDetail customerDetail = new CustomerDetail();
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(customerDetailDto.getCustomerId())
                    .orElseThrow(RuntimeException::new);
            customerDetail.setCustomer(customer);
        } catch (RuntimeException e) {
            System.out.println("Customer not found or soft deleted: " + customerDetailDto.getCustomerId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(customerDetailDto, customerDetail, "id", "customer");
        customerDetailDao.save(customerDetail);
        System.out.println("Created CustomerDetail: " + customerDetail);
        CustomerDetailDto savedCustomerDetailDto = convertToCustomerDetailDTO(customerDetail);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCustomerDetailDto);
    }


    public ResponseEntity<List<CustomerDetailDto>> readAllCustomerDetails() {
        List<CustomerDetail> customerDetailList = customerDetailDao.findByDeletedAtIsNull();
        List<CustomerDetailDto> customerDetailDtoList = getActiveCustomerDetails(customerDetailList);
        System.out.println("ListOfCustomerDetails: " + customerDetailDtoList);
        return ResponseEntity.status(HttpStatus.OK).body(customerDetailDtoList);
    }

    public ResponseEntity<CustomerDetailDto> readCustomerDetail(Long id) {
        try {
            CustomerDetail customerDetail = customerDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            CustomerDetailDto customerDetailDto = convertToCustomerDetailDTO(customerDetail);
            return ResponseEntity.status(HttpStatus.OK).body(customerDetailDto);
        } catch (RuntimeException e) {
            System.out.println("Customer Detail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<CustomerDetailDto> updateCustomerDetail(Long id, CustomerDetailDto customerDetailDto) {
        try {
            CustomerDetail existingCustomerDetail = customerDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(customerDetailDto, existingCustomerDetail, "id", "createdAt", "createdBy");
            CustomerDetail updatedCustomerDetail = customerDetailDao.save(existingCustomerDetail);
            System.out.println("Updated CustomerDetail:  " + updatedCustomerDetail);
            CustomerDetailDto customerDetailDto1 = convertToCustomerDetailDTO(updatedCustomerDetail);
            return ResponseEntity.status(HttpStatus.OK).body(customerDetailDto1);
        } catch (RuntimeException e) {
            System.out.println("Customer Detail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<CustomerDetailDto> softDeleteCustomerDetail(Long id) {
        try {
            CustomerDetail customerDetail = customerDetailDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            customerDetail.setDeletedAt(LocalDateTime.now());
            customerDetailDao.save(customerDetail);
            System.out.println("Deleted CustomerDetail: " + customerDetail);
            CustomerDetailDto customerDetailDto = convertToCustomerDetailDTO(customerDetail);
            return ResponseEntity.status(HttpStatus.OK).body(customerDetailDto);
        } catch (RuntimeException e) {
            System.out.println("Customer Detail not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public List<CustomerDetailDto> getActiveCustomerDetails(List<CustomerDetail> customerDetails) {
        return customerDetails.stream()
                .map(this::convertToCustomerDetailDTO)
                .collect(Collectors.toList());
    }

    public List<CustomerDetail> getCustomerDetailByCustomerId(Long id){
        return customerDetailDao.findByCustomerIdAndDeletedAtIsNull(id);
    }

    private CustomerDetailDto convertToCustomerDetailDTO(CustomerDetail customerDetail) {
        CustomerDetailDto dto = new CustomerDetailDto();
        dto.setId(customerDetail.getId());
        dto.setCustomerId(customerDetail.getCustomer().getId());
        dto.setCustomerName(customerDetail.getCustomer().getName());
        dto.setAdditionalDataKey(customerDetail.getAdditionalDataKey());
        dto.setAdditionalDataValue(customerDetail.getAdditionalDataValue());
        dto.setValidFrom(customerDetail.getValidFrom());
        dto.setValidTill(customerDetail.getValidTill());
        dto.setCreatedAt(customerDetail.getCreatedAt());
        dto.setUpdatedAt(customerDetail.getUpdatedAt());
        dto.setCreatedBy(customerDetail.getCreatedBy());
        dto.setModifiedBy(customerDetail.getModifiedBy());
        dto.setDeletedAt(customerDetail.getDeletedAt());
        dto.setVersion(customerDetail.getVersion());
        return dto;
    }

}
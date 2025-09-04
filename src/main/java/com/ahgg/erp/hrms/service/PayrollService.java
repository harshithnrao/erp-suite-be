package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.PayrollDao;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dto.PayrollDto;
import com.ahgg.erp.hrms.model.Payroll;
import com.ahgg.erp.hrms.model.Employee;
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
public class PayrollService {

    @Autowired
    private PayrollDao payrollDao;

    @Autowired
    private EmployeeDao employeeDao;

    public ResponseEntity<PayrollDto> createPayroll(PayrollDto dto) {
        Payroll payroll = new Payroll();
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(dto.getEmployeeId())
                    .orElseThrow(RuntimeException::new);
            payroll.setEmployee(employee);
        } catch (Exception e) {
            System.out.println("Employee not found or soft deleted: " + dto.getEmployeeId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        BeanUtils.copyProperties(dto, payroll, "id", "employee");
        Payroll createdPayroll = payrollDao.save(payroll);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdPayroll));
    }

    public ResponseEntity<List<PayrollDto>> readAllPayrolls() {
        List<Payroll> payrolls = payrollDao.findByDeletedAtIsNull();
        List<PayrollDto> dtos = payrolls.stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<PayrollDto> readPayroll(Long id) {
        try {
            Payroll payroll = payrollDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(payroll));
        } catch (RuntimeException e) {
            System.out.println("Payroll not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<PayrollDto> updatePayroll(Long id, PayrollDto dto) {
        try {
            Payroll payroll = payrollDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, payroll, "id", "createdBy", "createdAt", "employee");
            Payroll updatedPayroll = payrollDao.save(payroll);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedPayroll));
        } catch (RuntimeException e) {
            System.out.println("Payroll not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<PayrollDto> softDeletePayroll(Long id) {
        try {
            Payroll payroll = payrollDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            payroll.setDeletedAt(LocalDateTime.now());
            Payroll deletedPayroll = payrollDao.save(payroll);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedPayroll));
        } catch (RuntimeException e) {
            System.out.println("Payroll not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private PayrollDto convertToDto(Payroll payroll) {
        PayrollDto dto = new PayrollDto();
        dto.setId(payroll.getId());
        dto.setEmployeeId(payroll.getEmployee().getId());
        dto.setEmployeeName(payroll.getEmployee().getName());
        dto.setPayDate(payroll.getPayDate());
        dto.setGrossPay(payroll.getGrossPay());
        dto.setNetPay(payroll.getNetPay());
        dto.setDeductions(payroll.getDeductions());
        dto.setValidFrom(payroll.getValidFrom());
        dto.setValidTill(payroll.getValidTill());
        dto.setCreatedAt(payroll.getCreatedAt());
        dto.setUpdatedAt(payroll.getUpdatedAt());
        dto.setCreatedBy(payroll.getCreatedBy());
        dto.setModifiedBy(payroll.getModifiedBy());
        dto.setDeletedAt(payroll.getDeletedAt());
        dto.setVersion(payroll.getVersion());
        return dto;
    }

    public List<Payroll> getAllPayrollsByEmpId(Long id) {
        return payrollDao.findByEmployeeIdAndDeletedAtIsNull(id);
    }
}

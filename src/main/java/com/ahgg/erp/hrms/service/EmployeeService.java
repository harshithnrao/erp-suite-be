package com.ahgg.erp.hrms.service;

import com.ahgg.erp.fin.model.AuditSchedule;
import com.ahgg.erp.fin.service.AuditScheduleService;
import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.dao.DepartmentDao;
import com.ahgg.erp.hrms.dto.EmployeeDto;
import com.ahgg.erp.hrms.model.*;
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
public class EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    @Autowired
    private DepartmentDao departmentDao;

    @Autowired
    private LeaveRequestService leaveRequestService;

    @Autowired
    private DocumentService documentService;

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private PayrollService payrollService;

    @Autowired
    private AuditScheduleService auditScheduleService;

    @Autowired
    private LogService logService;

    public ResponseEntity<EmployeeDto> createEmployee(EmployeeDto dto) {
        Employee employee = new Employee();
        try {
            Department department = departmentDao.findByIdAndDeletedAtIsNull(dto.getDepartmentId())
                    .orElseThrow(RuntimeException::new);
            employee.setDepartment(department);
        } catch (Exception e) {
            System.out.println("Department not found or soft deleted: " + dto.getDepartmentId());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        if (employeeDao.existsByEmail(dto.getEmail())){
            System.out.println("Email already found : "+dto.getEmail());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        BeanUtils.copyProperties(dto, employee, "id", "department");
        Employee createdEmployee = employeeDao.save(employee);
        System.out.println("createdEmployee : " + createdEmployee);
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToDto(createdEmployee));
    }

    public ResponseEntity<List<EmployeeDto>> readAllEmployees() {
        List<Employee> employees = employeeDao.findByDeletedAtIsNull();
        List<EmployeeDto> dtos = employees.stream().map(this::convertToDto).collect(Collectors.toList());
        System.out.println("Employees : " + dtos);
        return ResponseEntity.status(HttpStatus.OK).body(dtos);
    }

    public ResponseEntity<EmployeeDto> readEmployee(Long id) {
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Employee :" + employee);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(employee));
        } catch (RuntimeException e) {
            System.out.println("Employee not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<EmployeeDto> updateEmployee(Long id, EmployeeDto dto) {
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(dto, employee, "id", "createdBy", "createdAt", "department", "email");
            Employee updatedEmployee = employeeDao.save(employee);
            System.out.println("Updated Employee : " + updatedEmployee);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(updatedEmployee));
        } catch (RuntimeException e) {
            System.out.println("Employee not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<EmployeeDto> softDeleteEmployee(Long id) {
        try {
            Employee employee = employeeDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            employee.setDeletedAt(LocalDateTime.now());
            Employee deletedEmployee = employeeDao.save(employee);
            System.out.println("SoftDeletedEmployee : " + deletedEmployee);

            List<LeaveRequest> leaveRequests = leaveRequestService.getAllLRByEmployeeId(id);
            leaveRequests.forEach(leaveRequest -> leaveRequestService.softDeleteLeaveRequest(leaveRequest.getId()));

            List<Document> documents = documentService.getAllDocumentsByEmpId(id);
            documents.forEach(document -> documentService.softDeleteDocument(document.getId()));

            List<Attendance> attendances = attendanceService.getAllAttendenceByEmpId(id);
            attendances.forEach(attendance -> attendanceService.softDeleteAttendance(attendance.getId()));

            List<Payroll> payrolls = payrollService.getAllPayrollsByEmpId(id);
            payrolls.forEach(payroll -> payrollService.softDeletePayroll(payroll.getId()));

            List<AuditSchedule> auditSchedules = auditScheduleService.getAllAuditSchedulesByEmpId(id);
            auditSchedules.forEach(auditSchedule -> auditScheduleService.softDeleteAuditSchedule(auditSchedule.getId()));

            List<Log> logs = logService.getAllLogByEmpId(id);
            logs.forEach(log -> logService.softDeleteLog(log.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(deletedEmployee));
        } catch (RuntimeException e) {
            System.out.println("Employee not found for Id :" + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    private EmployeeDto convertToDto(Employee employee) {
        EmployeeDto dto = new EmployeeDto();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setPassword(employee.getPassword());
        dto.setPhoneNumber(employee.getPhoneNumber());
        dto.setHireDate(employee.getHireDate());
        dto.setJobTitle(employee.getJobTitle());
        dto.setDepartmentId(employee.getDepartment().getId());
        dto.setStatus(employee.getStatus());
        dto.setValidFrom(employee.getValidFrom());
        dto.setValidTill(employee.getValidTill());
        dto.setCreatedAt(employee.getCreatedAt());
        dto.setUpdatedAt(employee.getUpdatedAt());
        dto.setCreatedBy(employee.getCreatedBy());
        dto.setModifiedBy(employee.getModifiedBy());
        dto.setDeletedAt(employee.getDeletedAt());
        dto.setVersion(employee.getVersion());
        return dto;
    }

    public List<Employee> getAllEmployeeByDepartmentId(Long id) {
        return employeeDao.findByDepartmentIdAndDeletedAtIsNull(id);
    }

    public Long getCountOfAllEmployees() {
        return employeeDao.countAllEmployees();
    }

    public ResponseEntity<EmployeeDto> loginEmployee(String email, String password) {
        if (!employeeDao.existsByEmail(email)){
            System.out.println("Email not found : "+email);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Employee employee = employeeDao.findByEmailAndPassword(email, password)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(convertToDto(employee));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

}

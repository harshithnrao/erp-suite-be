package com.ahgg.erp.hrms.service;

import com.ahgg.erp.hrms.dao.DepartmentDao;
import com.ahgg.erp.hrms.model.Department;
import com.ahgg.erp.hrms.model.Employee;
import com.ahgg.erp.hrms.model.Recruitment;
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
public class DepartmentService {

    @Autowired
    private DepartmentDao departmentDao;

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private RecruitmentService recruitmentService;

    public ResponseEntity<Department> createDepartment(Department department) {
        Department createdDepartment = departmentDao.save(department);
        System.out.println("CreatedDepartment : " + createdDepartment);
        return ResponseEntity.status(HttpStatus.CREATED).body((createdDepartment));
    }

    public ResponseEntity<List<Department>> readAllDepartments() {
        List<Department> departments = departmentDao.findByDeletedAtIsNull();
        System.out.println("Departments : " + departments);
        return ResponseEntity.status(HttpStatus.OK).body(departments);
    }

    public ResponseEntity<Department> readDepartment(Long id) {
        try {
            Department department = departmentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("Department : " + department);
            return ResponseEntity.status(HttpStatus.OK).body(department);
        } catch (RuntimeException e) {
            System.out.println("Department not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Department> updateDepartment(Long id, Department department) {
        try {
            Department exDepartment = departmentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(department, exDepartment, "id", "createdBy", "createdAt");
            Department updatedDepartment = departmentDao.save(exDepartment);
            return ResponseEntity.status(HttpStatus.OK).body(updatedDepartment);
        } catch (RuntimeException e) {
            System.out.println("Department not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<Department> softDeleteDepartment(Long id) {
        try {
            Department department = departmentDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            department.setDeletedAt(LocalDateTime.now());
            Department deletedDepartment = departmentDao.save(department);
            System.out.println("SoftDeleted Department :" + deletedDepartment);

            List<Employee> employees = employeeService.getAllEmployeeByDepartmentId(id);
            employees.forEach(employee -> employeeService.softDeleteEmployee(employee.getId()));

            List<Recruitment> recruitments=recruitmentService.getAllRecruitmentsByDepartmentId(id);
            recruitments.forEach(recruitment -> recruitmentService.softDeleteRecruitment(recruitment.getId()));

            return ResponseEntity.status(HttpStatus.OK).body(deletedDepartment);
        } catch (RuntimeException e) {
            System.out.println("Department not found for id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public ResponseEntity<Long> count() {
        return ResponseEntity.status(HttpStatus.OK).body(departmentDao.countByDeletedAtIsNull());
    }

    public Long getCountOfAllDepartments() {
        return departmentDao.countAllDepartments();
    }

}

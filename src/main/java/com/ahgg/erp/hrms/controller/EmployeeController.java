package com.ahgg.erp.hrms.controller;

import com.ahgg.erp.hrms.dto.EmployeeCountDto;
import com.ahgg.erp.hrms.dto.EmployeeDto;
import com.ahgg.erp.hrms.dto.EmployeeLoginDto;
import com.ahgg.erp.hrms.dto.EmployeeResponseDto;
import com.ahgg.erp.hrms.service.AuthenticationService;
import com.ahgg.erp.hrms.service.EmployeeService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@CrossOrigin("*")
public class EmployeeController {
    @Autowired
    private AuthenticationService authenticationService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto) {
//        String rawPassword = employeeDto.getPassword();
//        String hashedPassword = passwordEncoder.encode(rawPassword);
//        employeeDto.setPassword(hashedPassword);
        String encoded = passwordEncoder.encode(employeeDto.getPassword());
        employeeDto.setPassword(encoded);
        return employeeService.createEmployee(employeeDto);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> readAllEmployees() {
        return employeeService.readAllEmployees();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> readEmployee(@PathVariable Long id) {
        return employeeService.readEmployee(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(
            @PathVariable Long id, @RequestBody EmployeeDto employeeDto) {
        return employeeService.updateEmployee(id, employeeDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EmployeeDto> softDeleteEmployee(@PathVariable Long id) {
        return employeeService.softDeleteEmployee(id);
    }

    @GetMapping("/count")
    public ResponseEntity<EmployeeCountDto> getAllEmployeesCount() {
        Long employeeCount = employeeService.getCountOfAllEmployees();
        EmployeeCountDto response = new EmployeeCountDto("Total employees", employeeCount);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<EmployeeDto> loginEmployee(@RequestBody EmployeeLoginDto employeeLoginDto){
//        String rawPassword = employeeLoginDto.getPassword();
//        String hashedPassword = passwordEncoder.encode(rawPassword);
//        employeeLoginDto.setPassword(hashedPassword);
        return employeeService.loginEmployee(employeeLoginDto.getEmail(),employeeLoginDto.getPassword());
    }

    @PostMapping("/loginn")
    public ResponseEntity<EmployeeResponseDto> login(
            @RequestBody EmployeeLoginDto loginDto,
            HttpServletResponse response) {

        return authenticationService.authenticate(loginDto, response);
    }

    @PostMapping("/refresh")
    public ResponseEntity<EmployeeResponseDto> refreshToken(@CookieValue(name = "refresh_token", required = false) String refreshToken,
                                                            HttpServletResponse response) {
        if (refreshToken == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return authenticationService.refreshToken(refreshToken, response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@CookieValue(name = "refresh_token", required = false) String refreshToken,
                                       HttpServletResponse response) {
        return authenticationService.logout(refreshToken, response);
    }


}

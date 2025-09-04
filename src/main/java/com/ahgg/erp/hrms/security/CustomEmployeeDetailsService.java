package com.ahgg.erp.hrms.security;

import com.ahgg.erp.hrms.dao.EmployeeDao;
import com.ahgg.erp.hrms.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomEmployeeDetailsService implements UserDetailsService {
    private final EmployeeDao employeeDao;


    public CustomEmployeeDetailsService(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Employee employee = employeeDao.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("Email not found"+email));
        System.out.println("Employee status: " + employee.getStatus());
        System.out.println("Account enabled: " + !"suspended".equalsIgnoreCase(employee.getStatus()));

        return new CustomEmployeeDetails(employee);
    }
}

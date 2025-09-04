package com.ahgg.erp.crm.service;

import com.ahgg.erp.crm.model.*;
import com.ahgg.erp.crm.dao.CustomerDao;
import com.ahgg.erp.fin.model.ARAccount;
import com.ahgg.erp.fin.service.ARAccountService;
import com.ahgg.erp.scm.model.RateSheet;
import com.ahgg.erp.scm.service.RateSheetService;
import jakarta.transaction.Transactional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CustomerService {

    @Autowired
    CustomerDao customerDao;

    @Autowired
    CustomerDetailService customerDetailService;

    @Autowired
    RateSheetService rateSheetService;

    @Autowired
    LeadService leadService;

    @Autowired
    ProposalService proposalService;

    @Autowired
    ContractService contractService;

    @Autowired
    ARAccountService ARAccountService;

    public ResponseEntity<Customer> createCustomer(Customer customer) {
        if (customerDao.existsByEmail(customer.getEmail())){
            System.out.println("Email already used : "+customer.getEmail());
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Customer customer1 = customerDao.save(customer);
        System.out.println("createdCustomer: " + customer1);
        return ResponseEntity.status(HttpStatus.CREATED).body(customer1);
    }

    public ResponseEntity<List<Customer>> readAllCustomers() {
        List<Customer> customerList = customerDao.findByDeletedAtIsNull();
        System.out.println("ListOfCustomer: " + customerList);
        return ResponseEntity.status(HttpStatus.OK).body(customerList);
    }

    public ResponseEntity<Customer> readCustomer(Long id) {
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            System.out.println("customer: " + customer);
            return ResponseEntity.status(HttpStatus.OK).body(customer);
        } catch (RuntimeException e) {
            System.out.println("customer not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }


    public ResponseEntity<Customer> updateCustomer(Long id, Customer customer) {
        try {
            Customer exCustomer = customerDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            BeanUtils.copyProperties(customer, exCustomer, "id", "createdAt", "createdBy");
            Customer updatedCustomer = customerDao.save(exCustomer);
            System.out.println("updatedCustomer: " + updatedCustomer);
            return ResponseEntity.status(HttpStatus.OK).body(updatedCustomer);
        } catch (RuntimeException e) {
            System.out.println("Customer not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @Transactional
    public ResponseEntity<Customer> softDeleteCustomer(Long id) {
        try {
            Customer customer = customerDao.findByIdAndDeletedAtIsNull(id)
                    .orElseThrow(RuntimeException::new);
            customer.setDeletedAt(LocalDateTime.now());
            Customer deletedCustomer = customerDao.save(customer);

            List<CustomerDetail> lCD = customerDetailService.getCustomerDetailByCustomerId(id);
            lCD.forEach(cd -> customerDetailService.softDeleteCustomerDetail(cd.getId()));

            List<RateSheet> rateSheets = rateSheetService.getRateSheetByCustomerId(id);
            rateSheets.forEach(rateSheet -> rateSheetService.softDeleteRateSheet(rateSheet.getId()));

            List<Lead> leads = leadService.getAllLeadsByCustomerId(id);
            leads.forEach(lead -> leadService.softDeleteLead(lead.getId()));

            List<Proposal> proposals = proposalService.getAllProposalsByCustomerId(id);
            proposals.forEach(proposal -> proposalService.softDeleteProposal(proposal.getId()));

            List<Contract> contracts = contractService.getAllContractsByCustomerId(id);
            contracts.forEach(contract -> contractService.softDeleteContract(contract.getId()));

            List<ARAccount> ARAccounts = ARAccountService.getArsByCustomerId(id);
            ARAccounts.forEach(ARAccount -> ARAccountService.softDeleteAccountReceivable(ARAccount.getId()));

            System.out.println("deletedCustomer:     " + customer);
            return ResponseEntity.status(HttpStatus.OK).body(deletedCustomer);
        } catch (RuntimeException e) {
            System.out.println("Customer Not Found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    public Long getCountOfAllCustomers() {
        return customerDao.countAllCustomers();
    }


    public ResponseEntity<Customer> verifyCustomer(String email, String password) {
        if (!customerDao.existsByEmail(email)){
            System.out.println("Email not found : "+email);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        try {
            Customer customer = customerDao.findByEmailAndPassword(email, password)
                    .orElseThrow(RuntimeException::new);
            return ResponseEntity.status(HttpStatus.OK).body(customer);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}

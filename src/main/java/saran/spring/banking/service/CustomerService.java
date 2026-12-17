package saran.spring.banking.service;

import saran.spring.banking.dto.CustomerRequest;
import saran.spring.banking.dto.CustomerResponse;

import java.util.List;

public interface CustomerService {



    CustomerResponse getCustomerById(Long id);


    void deleteCustomer(Long id);
}
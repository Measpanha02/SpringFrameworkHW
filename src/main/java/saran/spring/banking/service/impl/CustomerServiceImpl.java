package saran.spring.banking.service.impl;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import saran.spring.banking.dto.CustomerRequest;
import saran.spring.banking.dto.CustomerResponse;
import saran.spring.banking.entity.Customer;
import saran.spring.banking.repository.CustomerRepository;
import saran.spring.banking.service.CustomerService;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
        Customer customer = new Customer();
    }

    @Override
        return customerRepository.findAll()
                .stream()
                .toList();
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
    }

    @Override
    }

    @Override
    public void deleteCustomer(Long id) {

    }

    }
}
package saran.spring.banking.contorller;

import saran.spring.banking.dto.CustomerRequest;
import saran.spring.banking.dto.CustomerResponse;
import saran.spring.banking.service.CustomerService;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    }

    @GetMapping
    }

    @GetMapping("/{id}")
    }

    @PutMapping("/{id}")
    }

    @DeleteMapping("/{id}")
        customerService.deleteCustomer(id);
    }
}
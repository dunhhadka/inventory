package org.example.loyalty.loyalty.interfaces.rest;

import lombok.extern.slf4j.Slf4j;
import org.example.loyalty.loyalty.domain.Address;
import org.example.loyalty.loyalty.domain.Customer;
import org.example.loyalty.loyalty.domain.CustomerRepository;
import org.springframework.data.util.Pair;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public void createCustomer() {
        var customer = new Customer();
        customer.setName("Ha Van Dung");
        customer.setEmail("dung.havan@gmail.com");
        customer.setPhone("0836023098");
        customer.setCreatedAt(LocalDateTime.now());

        var address = new Address();
        address.setAddress("Thanh Hoa");
        address.setType(Address.TargetType.CUSTOMER);

        customer.setAddresses(List.of(address));

        this.customerRepository.save(customer);
    }

    @GetMapping("/get")
    public void getCustomer() {
        var customers = this.customerRepository.findByIdIn(List.of(1, 2, 3, 4, 5));

        if (customers.isEmpty()) return;

        for (var customer : customers) {
            var addresses = customer.getAddresses();
            if (addresses == null || addresses.isEmpty()) {
                log.info("customers have no address");
                continue;
            }

            addresses.forEach(address -> log.info(address.getAddress()));
        }
    }

    @GetMapping("/count")
    public Pair<Long, List<Customer>> countCustomers() {
        return Pair.of(this.customerRepository.count(), this.customerRepository.findAll());
    }
}

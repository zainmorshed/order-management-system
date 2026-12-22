package com.zainmorshed.order_management_system.Service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import java.util.List;

import com.zainmorshed.order_management_system.entity.Customer;
import com.zainmorshed.order_management_system.repository.CustomerRepository;

@Service // this annotaion tells Spring: "This class contains business logic and should be managed as a Spring bean."
//Spring automatically detects this class during component scanning and manages its lifecycle, allowing other classes (like controllers) to inject it.
public class CustomerService {

    
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }
}


// What does stereotype mean?

// A stereotype is essentially an annotation that identifies what role a class plays in your application.

// You'll encounter three common ones:
// Annotation	Purpose
// @Component	General Spring-managed component
// @Service	Business logic layer
// @Repository	Database access layer
// They're all part of Spring's component-scanning mechanism.


// What is Optional<Customer>?
// Optional is a Java class that represents a value that might or might not exist.

// Consider:
// public Optional<Customer> getCustomerById(Long id) {
//     return customerRepository.findById(id);
// }


// Imagine someone requests customer ID 5.

// There are two possibilities:

// Scenario A: Customer exists

// The method returns an Optional containing the customer.

// Scenario B: Customer doesn't exist
package com.example.DAOHibernateDemo.controller;

import com.example.DAOHibernateDemo.entity.Customer;
import com.example.DAOHibernateDemo.repository.CustomerRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final CustomerRepository customerRepository;

    public PersonController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping("/by-city")
    public List<Customer> getCustomersByCity(@RequestParam String city) {
        return customerRepository.getPersonsByCity(city);

    }
}

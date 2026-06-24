package com.formtiket.formtiket.service;

import com.formtiket.formtiket.entity.Customers;
import com.formtiket.formtiket.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customers register(Customers customer) {
        return customerRepository.save(customer);
    }

    public Customers login(String email, String password) {
        return customerRepository.findByEmail(email)
                .filter(c -> c.getPassword().equals(password))
                .orElse(null);
    }
}
package com.zencoding.ecommerce.customer;

import com.zencoding.ecommerce.exception.CustomerNotFoundException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;

    public String create(CustomerRequest request) {
        var customer = customerRepository.save(customerMapper.toEntity(request));
        return customer.getId();
    }

    public void update(@Valid CustomerRequest request) {
        var customer = customerRepository.findById(request.getId())
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        customerMapper.mergeCustomer(customer, request);
    }

    public List<CustomerResponse> findAll() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::toResponse)
                .toList();
    }

    public Boolean customerExist(String id) {
        return customerRepository.findById(id).isPresent();
    }

    public CustomerResponse findById(String id) {
        return customerRepository.findById(id)
                .map(customerMapper::toResponse)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));
    }


    public void delete(String id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException("Customer not found"));

        customerRepository.delete(customer);
    }
}

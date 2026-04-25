package com.wealth.customer.controller;

import java.util.List;

import com.wealth.common.api.ApiResponse;
import com.wealth.common.api.CustomerView;
import com.wealth.customer.dto.CustomerUpsertRequest;
import com.wealth.customer.entity.Customer;
import com.wealth.customer.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerRepository customerRepository;

    public CustomerController(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @GetMapping
    public ApiResponse<List<CustomerView>> list() {
        return ApiResponse.success(customerRepository.findAll().stream().map(this::toView).toList());
    }

    @GetMapping("/{id}")
    public ApiResponse<CustomerView> detail(@PathVariable("id") Long id) {
        return customerRepository.findById(id)
                .map(customer -> ApiResponse.success(toView(customer)))
                .orElseGet(() -> ApiResponse.fail("customer not found"));
    }

    @PostMapping
    public ApiResponse<CustomerView> create(@Valid @RequestBody CustomerUpsertRequest request) {
        Customer saved = customerRepository.save(toEntity(null, request));
        return ApiResponse.success("customer created", toView(saved));
    }

    @PutMapping("/{id}")
    public ApiResponse<CustomerView> update(@PathVariable("id") Long id, @Valid @RequestBody CustomerUpsertRequest request) {
        if (!customerRepository.existsById(id)) {
            return ApiResponse.fail("customer not found");
        }
        Customer saved = customerRepository.save(toEntity(id, request));
        return ApiResponse.success("customer updated", toView(saved));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable("id") Long id) {
        if (!customerRepository.existsById(id)) {
            return ApiResponse.fail("customer not found");
        }
        customerRepository.deleteById(id);
        return ApiResponse.success("customer deleted", null);
    }

    private CustomerView toView(Customer customer) {
        return new CustomerView(
                customer.getId(),
                customer.getName(),
                customer.getRiskLevel(),
                customer.getAvailableBalance(),
                customer.getEmail()
        );
    }

    private Customer toEntity(Long id, CustomerUpsertRequest request) {
        return new Customer(
                id,
                request.name(),
                request.riskLevel(),
                request.availableBalance(),
                request.email()
        );
    }
}

package com.customerservice.service;

import com.customerservice.dto.request.CreateCustomerRequest;
import com.customerservice.dto.request.UpdateCustomerRequest;
import com.customerservice.dto.response.CustomerResponse;
import java.util.List;

public interface CustomerService {

    CustomerResponse createCustomer(CreateCustomerRequest request);

    CustomerResponse getCustomerById(Long id);

    List<CustomerResponse> getAllCustomers();

    CustomerResponse updateCustomer(Long id, UpdateCustomerRequest request);

    void deleteCustomer(Long id);

    CustomerResponse searchCustomerByEmail(String email);

    List<CustomerResponse> searchCustomersByName(String name);

    long getTotalCustomersCount();
}
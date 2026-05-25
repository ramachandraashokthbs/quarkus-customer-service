package com.customerservice.mapper;

import com.customerservice.dto.request.CreateCustomerRequest;
import com.customerservice.dto.request.UpdateCustomerRequest;
import com.customerservice.dto.response.CustomerResponse;
import com.customerservice.entity.Customer;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class CustomerMapper {

    public CustomerResponse toResponse(Customer customer) {
        if (customer == null) {
            return null;
        }
        return new CustomerResponse(
                customer.id,
                customer.name,
                customer.email,
                customer.phone,
                customer.address,
                customer.isActive,
                customer.createdAt,
                customer.updatedAt
        );
    }

    public Customer toEntity(CreateCustomerRequest request) {
        if (request == null) {
            return null;
        }
        Customer customer = new Customer();
        customer.name = request.getName();
        customer.email = request.getEmail();
        customer.phone = request.getPhone();
        customer.address = request.getAddress();
        return customer;
    }

    public void updateEntity(UpdateCustomerRequest request, Customer customer) {
        if (request == null || customer == null) {
            return;
        }
        if (request.getName() != null) {
            customer.name = request.getName();
        }
        if (request.getEmail() != null) {
            customer.email = request.getEmail();
        }
        if (request.getPhone() != null) {
            customer.phone = request.getPhone();
        }
        if (request.getAddress() != null) {
            customer.address = request.getAddress();
        }
    }
}
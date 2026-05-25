package com.customerservice.service.impl;

import com.customerservice.constants.Constants;
import com.customerservice.dto.request.CreateCustomerRequest;
import com.customerservice.dto.request.UpdateCustomerRequest;
import com.customerservice.dto.response.CustomerResponse;
import com.customerservice.entity.Customer;
import com.customerservice.exception.CustomerServiceException;
import com.customerservice.mapper.CustomerMapper;
import com.customerservice.repository.CustomerRepository;
import com.customerservice.service.CustomerService;
import com.customerservice.service.notification.NotificationService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.jboss.logging.Logger;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class CustomerServiceImpl implements CustomerService {

    private static final Logger logger = Logger.getLogger(CustomerServiceImpl.class);

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final NotificationService notificationService;

    @Inject
    public CustomerServiceImpl(CustomerRepository customerRepository, 
                             CustomerMapper customerMapper,
                             NotificationService notificationService) {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public CustomerResponse createCustomer(CreateCustomerRequest request) {
        logger.infof("Creating customer with email: %s", request.getEmail());

        if (customerRepository.existsByEmail(request.getEmail())) {
            logger.warnf("Customer with email %s already exists", request.getEmail());
            throw new CustomerServiceException(
                    Constants.CUSTOMER_EMAIL_EXISTS,
                    "EMAIL_ALREADY_EXISTS",
                    409
            );
        }

        Customer customer = customerMapper.toEntity(request);
        customerRepository.persist(customer);
        
        logger.infof("Customer created successfully with ID: %d", customer.id);
        
        notificationService.notifyCustomerCreated(customer);

        return customerMapper.toResponse(customer);
    }

    @Override
    public CustomerResponse getCustomerById(Long id) {
        logger.debugf("Fetching customer with ID: %d", id);

        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            logger.warnf("Customer with ID %d not found", id);
            throw new CustomerServiceException(
                    Constants.CUSTOMER_NOT_FOUND,
                    "CUSTOMER_NOT_FOUND",
                    404
            );
        }

        return customerMapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponse> getAllCustomers() {
        logger.debug("Fetching all active customers");

        List<Customer> customers = customerRepository.findAllActive();
        return customers.stream()
                .map(customerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public CustomerResponse updateCustomer(Long id, UpdateCustomerRequest request) {
        logger.infof("Updating customer with ID: %d", id);

        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            logger.warnf("Customer with ID %d not found", id);
            throw new CustomerServiceException(
                    Constants.CUSTOMER_NOT_FOUND,
                    "CUSTOMER_NOT_FOUND",
                    404
            );
        }

        if (request.getEmail() != null && !request.getEmail().equals(customer.email)) {
            if (customerRepository.existsByEmailExceptId(request.getEmail(), id)) {
                logger.warnf("Email %s is already in use", request.getEmail());
                throw new CustomerServiceException(
                        Constants.CUSTOMER_EMAIL_EXISTS,
                        "EMAIL_ALREADY_EXISTS",
                        409
                );
            }
        }

        customerMapper.updateEntity(request, customer);
        customerRepository.persist(customer);

        logger.infof("Customer with ID %d updated successfully", id);
        notificationService.notifyCustomerUpdated(customer);

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional
    public void deleteCustomer(Long id) {
        logger.infof("Deleting customer with ID: %d", id);

        Customer customer = customerRepository.findById(id);
        if (customer == null) {
            logger.warnf("Customer with ID %d not found", id);
            throw new CustomerServiceException(
                    Constants.CUSTOMER_NOT_FOUND,
                    "CUSTOMER_NOT_FOUND",
                    404
            );
        }

        customer.isActive = false;
        customerRepository.persist(customer);

        logger.infof("Customer with ID %d marked as inactive", id);
        notificationService.notifyCustomerDeleted(customer);
    }

    @Override
    public CustomerResponse searchCustomerByEmail(String email) {
        logger.debugf("Searching customer by email: %s", email);

        Customer customer = customerRepository.findByEmail(email)
                .orElseThrow(() -> new CustomerServiceException(
                        Constants.CUSTOMER_NOT_FOUND,
                        "CUSTOMER_NOT_FOUND",
                        404
                ));

        return customerMapper.toResponse(customer);
    }

    @Override
    public List<CustomerResponse> searchCustomersByName(String name) {
        logger.debugf("Searching customers by name: %s", name);

        List<Customer> customers = customerRepository.findByNameContaining(name);
        return customers.stream()
                .map(customerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public long getTotalCustomersCount() {
        long count = customerRepository.countActive();
        logger.debugf("Total active customers count: %d", count);
        return count;
    }
}
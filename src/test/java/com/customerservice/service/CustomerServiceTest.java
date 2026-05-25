package com.customerservice.service;

import com.customerservice.dto.request.CreateCustomerRequest;
import com.customerservice.dto.response.CustomerResponse;
import com.customerservice.entity.Customer;
import com.customerservice.exception.CustomerServiceException;
import com.customerservice.mapper.CustomerMapper;
import com.customerservice.repository.CustomerRepository;
import com.customerservice.service.impl.CustomerServiceImpl;
import com.customerservice.service.notification.NotificationService;
import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@QuarkusTest
@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerMapper customerMapper;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private CustomerServiceImpl customerService;

    private Customer testCustomer;
    private CreateCustomerRequest createRequest;
    private CustomerResponse customerResponse;

    @BeforeEach
    public void setUp() {
        testCustomer = new Customer();
        testCustomer.id = 1L;
        testCustomer.name = "John Doe";
        testCustomer.email = "john@example.com";
        testCustomer.phone = "+1234567890";
        testCustomer.address = "123 Main St";
        testCustomer.isActive = true;
        testCustomer.createdAt = LocalDateTime.now();
        testCustomer.updatedAt = LocalDateTime.now();

        createRequest = new CreateCustomerRequest("John Doe", "john@example.com", "+1234567890", "123 Main St");

        customerResponse = new CustomerResponse(1L, "John Doe", "john@example.com", "+1234567890", "123 Main St", true,
                LocalDateTime.now(), LocalDateTime.now());
    }

    @Test
    public void testCreateCustomerSuccess() {
        when(customerRepository.existsByEmail(createRequest.getEmail())).thenReturn(false);
        when(customerMapper.toEntity(createRequest)).thenReturn(testCustomer);
        when(customerMapper.toResponse(testCustomer)).thenReturn(customerResponse);

        CustomerResponse result = customerService.createCustomer(createRequest);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(customerRepository, times(1)).persist(testCustomer);
        verify(notificationService, times(1)).notifyCustomerCreated(testCustomer);
    }

    @Test
    public void testCreateCustomerEmailAlreadyExists() {
        when(customerRepository.existsByEmail(createRequest.getEmail())).thenReturn(true);

        assertThrows(CustomerServiceException.class, () -> customerService.createCustomer(createRequest));
    }

    @Test
    public void testGetCustomerByIdSuccess() {
        when(customerRepository.findById(1L)).thenReturn(testCustomer);
        when(customerMapper.toResponse(testCustomer)).thenReturn(customerResponse);

        CustomerResponse result = customerService.getCustomerById(1L);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
    }

    @Test
    public void testGetCustomerByIdNotFound() {
        when(customerRepository.findById(99L)).thenReturn(null);

        assertThrows(CustomerServiceException.class, () -> customerService.getCustomerById(99L));
    }
}
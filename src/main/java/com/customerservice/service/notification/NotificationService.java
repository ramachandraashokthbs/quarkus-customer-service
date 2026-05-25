package com.customerservice.service.notification;

import com.customerservice.entity.Customer;

public interface NotificationService {

    void notifyCustomerCreated(Customer customer);

    void notifyCustomerUpdated(Customer customer);

    void notifyCustomerDeleted(Customer customer);

    void sendEmail(String email, String subject, String body);
}
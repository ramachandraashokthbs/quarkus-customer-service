package com.customerservice.service.notification.impl;

import com.customerservice.entity.Customer;
import com.customerservice.service.notification.NotificationService;
import jakarta.enterprise.context.ApplicationScoped;
import org.jboss.logging.Logger;

@ApplicationScoped
public class EmailNotificationServiceImpl implements NotificationService {

    private static final Logger logger = Logger.getLogger(EmailNotificationServiceImpl.class);

    @Override
    public void notifyCustomerCreated(Customer customer) {
        logger.infof("Sending customer creation notification to: %s", customer.email);
        sendEmail(customer.email, 
                "Welcome to Our Service",
                "Dear " + customer.name + ",\n\nWelcome! Your account has been created successfully.");
    }

    @Override
    public void notifyCustomerUpdated(Customer customer) {
        logger.infof("Sending customer update notification to: %s", customer.email);
        sendEmail(customer.email, 
                "Account Updated",
                "Dear " + customer.name + ",\n\nYour account has been updated successfully.");
    }

    @Override
    public void notifyCustomerDeleted(Customer customer) {
        logger.infof("Sending customer deletion notification to: %s", customer.email);
        sendEmail(customer.email, 
                "Account Closed",
                "Dear " + customer.name + ",\n\nYour account has been closed.");
    }

    @Override
    public void sendEmail(String email, String subject, String body) {
        try {
            logger.infof("Sending email to: %s with subject: %s", email, subject);
            // Integration point for email service (SendGrid, AWS SES, etc.)
            // Example: emailClient.send(new EmailRequest(email, subject, body));
            logger.infof("Email sent successfully to: %s", email);
        } catch (Exception e) {
            logger.errorf("Failed to send email to: %s - %s", email, e.getMessage());
        }
    }
}
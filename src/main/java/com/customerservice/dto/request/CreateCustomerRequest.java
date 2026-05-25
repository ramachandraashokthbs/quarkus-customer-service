package com.customerservice.dto.request;

import jakarta.validation.constraints.*;
import com.customerservice.constants.Constants;

public class CreateCustomerRequest {

    @NotBlank(message = "Name is required")
    @Size(min = Constants.MIN_NAME_LENGTH, max = Constants.MAX_NAME_LENGTH, 
            message = "Name must be between " + Constants.MIN_NAME_LENGTH + " and " + Constants.MAX_NAME_LENGTH + " characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @Pattern(regexp = Constants.PHONE_REGEX, message = "Phone number format is invalid")
    private String phone;

    @Size(max = Constants.MAX_ADDRESS_LENGTH, message = "Address cannot exceed " + Constants.MAX_ADDRESS_LENGTH + " characters")
    private String address;

    public CreateCustomerRequest() {
    }

    public CreateCustomerRequest(String name, String email, String phone, String address) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
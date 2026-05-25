package com.customerservice.constants;

public final class Constants {

    public static final String API_VERSION = "v1";
    public static final String API_BASE_PATH = "/api/" + API_VERSION;
    public static final String CUSTOMERS_ENDPOINT = "/customers";

    public static final String PHONE_REGEX = "^\\+?1?\\d{9,15}$";
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public static final int MAX_NAME_LENGTH = 100;
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_ADDRESS_LENGTH = 255;
    public static final int MAX_PHONE_LENGTH = 20;

    public static final String SUCCESS_MESSAGE = "Operation completed successfully";
    public static final String CUSTOMER_NOT_FOUND = "Customer not found";
    public static final String CUSTOMER_EMAIL_EXISTS = "Customer with this email already exists";
    public static final String VALIDATION_ERROR = "Validation error occurred";
    public static final String INTERNAL_ERROR = "Internal server error";

    private Constants() {
        throw new AssertionError("Cannot instantiate constants class");
    }
}
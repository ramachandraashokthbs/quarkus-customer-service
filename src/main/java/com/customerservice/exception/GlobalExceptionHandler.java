package com.customerservice.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import org.jboss.logging.Logger;
import java.util.ArrayList;
import java.util.List;

@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {

    private static final Logger logger = Logger.getLogger(GlobalExceptionHandler.class);

    @Override
    public Response toResponse(Exception exception) {
        logger.error("Exception occurred", exception);

        if (exception instanceof CustomerServiceException) {
            return handleCustomerServiceException((CustomerServiceException) exception);
        }

        if (exception instanceof ConstraintViolationException) {
            return handleConstraintViolationException((ConstraintViolationException) exception);
        }

        return handleGenericException(exception);
    }

    private Response handleCustomerServiceException(CustomerServiceException exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                exception.getErrorCode(),
                exception.getMessage(),
                exception.getStatusCode()
        );
        return Response.status(exception.getStatusCode()).entity(errorResponse).build();
    }

    private Response handleConstraintViolationException(ConstraintViolationException exception) {
        List<ErrorResponse.FieldError> fieldErrors = new ArrayList<>();
        for (ConstraintViolation<?> violation : exception.getConstraintViolations()) {
            fieldErrors.add(new ErrorResponse.FieldError(
                    violation.getPropertyPath().toString(),
                    violation.getMessage()
            ));
        }

        ErrorResponse errorResponse = new ErrorResponse("VALIDATION_ERROR", "Validation failed", 400);
        errorResponse.setFieldErrors(fieldErrors);
        return Response.status(400).entity(errorResponse).build();
    }

    private Response handleGenericException(Exception exception) {
        ErrorResponse errorResponse = new ErrorResponse(
                "INTERNAL_ERROR",
                "An unexpected error occurred",
                500
        );
        return Response.status(500).entity(errorResponse).build();
    }
}
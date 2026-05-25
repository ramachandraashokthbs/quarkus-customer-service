package com.customerservice.controller;

import com.customerservice.constants.Constants;
import com.customerservice.dto.request.CreateCustomerRequest;
import com.customerservice.dto.request.UpdateCustomerRequest;
import com.customerservice.dto.response.ApiResponse;
import com.customerservice.dto.response.CustomerResponse;
import com.customerservice.service.CustomerService;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.logging.Logger;
import java.util.List;

@Path(Constants.API_BASE_PATH + Constants.CUSTOMERS_ENDPOINT)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Tag(name = "Customer Management", description = "APIs for managing customers")
public class CustomerController {

    private static final Logger logger = Logger.getLogger(CustomerController.class);

    private final CustomerService customerService;

    @Inject
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @POST
    @Operation(summary = "Create a new customer", description = "Creates a new customer with the provided details")
    @APIResponse(responseCode = "201", description = "Customer created successfully",
            content = @Content(schema = @Schema(implementation = CustomerResponse.class)))
    @APIResponse(responseCode = "400", description = "Validation error")
    @APIResponse(responseCode = "409", description = "Email already exists")
    public Response createCustomer(@Valid CreateCustomerRequest request) {
        logger.infof("POST /api/v1/customers - Creating customer with email: %s", request.getEmail());
        
        CustomerResponse response = customerService.createCustomer(request);
        return Response.status(201)
                .entity(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, response, "CREATED"))
                .build();
    }

    @GET
    @Path("/{id}")
    @Operation(summary = "Get customer by ID", description = "Retrieves customer details by their ID")
    @APIResponse(responseCode = "200", description = "Customer found",
            content = @Content(schema = @Schema(implementation = CustomerResponse.class)))
    @APIResponse(responseCode = "404", description = "Customer not found")
    public Response getCustomerById(
            @Parameter(description = "Customer ID", required = true)
            @PathParam("id") Long id) {
        logger.infof("GET /api/v1/customers/%d - Fetching customer", id);
        
        CustomerResponse response = customerService.getCustomerById(id);
        return Response.ok(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, response)).build();
    }

    @GET
    @Operation(summary = "Get all customers", description = "Retrieves all active customers")
    @APIResponse(responseCode = "200", description = "Customers retrieved successfully")
    public Response getAllCustomers() {
        logger.info("GET /api/v1/customers - Fetching all customers");
        
        List<CustomerResponse> responses = customerService.getAllCustomers();
        return Response.ok(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, responses)).build();
    }

    @PUT
    @Path("/{id}")
    @Operation(summary = "Update customer", description = "Updates an existing customer's information")
    @APIResponse(responseCode = "200", description = "Customer updated successfully",
            content = @Content(schema = @Schema(implementation = CustomerResponse.class)))
    @APIResponse(responseCode = "404", description = "Customer not found")
    @APIResponse(responseCode = "409", description = "Email already exists")
    public Response updateCustomer(
            @Parameter(description = "Customer ID", required = true)
            @PathParam("id") Long id,
            @Valid UpdateCustomerRequest request) {
        logger.infof("PUT /api/v1/customers/%d - Updating customer", id);
        
        CustomerResponse response = customerService.updateCustomer(id, request);
        return Response.ok(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, response)).build();
    }

    @DELETE
    @Path("/{id}")
    @Operation(summary = "Delete customer", description = "Deletes/deactivates a customer")
    @APIResponse(responseCode = "204", description = "Customer deleted successfully")
    @APIResponse(responseCode = "404", description = "Customer not found")
    public Response deleteCustomer(
            @Parameter(description = "Customer ID", required = true)
            @PathParam("id") Long id) {
        logger.infof("DELETE /api/v1/customers/%d - Deleting customer", id);
        
        customerService.deleteCustomer(id);
        return Response.noContent().build();
    }

    @GET
    @Path("/search/email")
    @Operation(summary = "Search customer by email", description = "Searches for a customer using email address")
    @APIResponse(responseCode = "200", description = "Customer found",
            content = @Content(schema = @Schema(implementation = CustomerResponse.class)))
    @APIResponse(responseCode = "404", description = "Customer not found")
    public Response searchByEmail(
            @Parameter(description = "Email address", required = true)
            @QueryParam("email") String email) {
        logger.infof("GET /api/v1/customers/search/email - Searching customer by email: %s", email);
        
        CustomerResponse response = customerService.searchCustomerByEmail(email);
        return Response.ok(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, response)).build();
    }

    @GET
    @Path("/search/name")
    @Operation(summary = "Search customers by name", description = "Searches for customers by name (partial match)")
    @APIResponse(responseCode = "200", description = "Customers found")
    public Response searchByName(
            @Parameter(description = "Customer name", required = true)
            @QueryParam("name") String name) {
        logger.infof("GET /api/v1/customers/search/name - Searching customers by name: %s", name);
        
        List<CustomerResponse> responses = customerService.searchCustomersByName(name);
        return Response.ok(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, responses)).build();
    }

    @GET
    @Path("/count")
    @Operation(summary = "Get total customers count", description = "Returns the total number of active customers")
    @APIResponse(responseCode = "200", description = "Count retrieved successfully")
    public Response getTotalCount() {
        logger.info("GET /api/v1/customers/count - Getting total customers count");
        
        long count = customerService.getTotalCustomersCount();
        return Response.ok(new ApiResponse<>(true, Constants.SUCCESS_MESSAGE, count)).build();
    }
}
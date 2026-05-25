package com.customerservice.controller;

import com.customerservice.dto.request.CreateCustomerRequest;
import com.customerservice.dto.response.CustomerResponse;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.*;

@QuarkusTest
public class CustomerControllerTest {

    @Test
    public void testCreateCustomerSuccess() {
        CreateCustomerRequest request = new CreateCustomerRequest(
                "John Doe",
                "john.doe@example.com",
                "+1234567890",
                "123 Main St"
        );

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/api/v1/customers")
                .then()
                .statusCode(201)
                .body("success", equalTo(true))
                .body("data.name", equalTo("John Doe"))
                .body("data.email", equalTo("john.doe@example.com"));
    }

    @Test
    public void testCreateCustomerValidationError() {
        CreateCustomerRequest request = new CreateCustomerRequest(
                "", // Invalid: empty name
                "invalid-email", // Invalid email format
                "123", // Invalid phone
                "123 Main St"
        );

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/api/v1/customers")
                .then()
                .statusCode(400)
                .body("success", equalTo(false));
    }

    @Test
    public void testGetCustomerByIdSuccess() {
        given()
                .when()
                .get("/api/v1/customers/1")
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void testGetCustomerByIdNotFound() {
        given()
                .when()
                .get("/api/v1/customers/99999")
                .then()
                .statusCode(404)
                .body("success", equalTo(false));
    }

    @Test
    public void testGetAllCustomers() {
        given()
                .when()
                .get("/api/v1/customers")
                .then()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("data", instanceOf(java.util.List.class));
    }

    @Test
    public void testUpdateCustomerSuccess() {
        CreateCustomerRequest updateRequest = new CreateCustomerRequest(
                "Jane Doe",
                "jane.doe@example.com",
                "+9876543210",
                "456 Oak Ave"
        );

        given()
                .contentType(ContentType.JSON)
                .body(updateRequest)
                .when()
                .put("/api/v1/customers/1")
                .then()
                .statusCode(200)
                .body("success", equalTo(true));
    }

    @Test
    public void testDeleteCustomerSuccess() {
        given()
                .when()
                .delete("/api/v1/customers/1")
                .then()
                .statusCode(204);
    }
}
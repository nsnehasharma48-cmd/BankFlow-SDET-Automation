package org.example.Api;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

import io.restassured.response.Response;

//import static io.restassured.RestAssured.given;
public class CustomerApi {


    public Response createCustomer(String requestBody) {

        return given()
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post("/users/add");


    }


    public Response getCustomer(int customerId) {
        return given()
                .pathParam("id", customerId)
                .when()
                .get("/users/{id}");


    }

    public Response updateCustomer(
            int customerId,
            String requestBody) {

        return given()
                .header("Content-Type", "application/json")
                .pathParam("id", customerId)
                .body(requestBody)
                .when()
                .put("/users/{id}");


    }


}






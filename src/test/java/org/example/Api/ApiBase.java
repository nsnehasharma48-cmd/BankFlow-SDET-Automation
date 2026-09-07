package org.example.Api;

import io.restassured.RestAssured;
public class ApiBase {


    public static void setUp() {

        RestAssured.baseURI = "https://dummyjson.com";
    }



}

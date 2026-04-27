package com.qa.restfullbooker.base;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeSuite;

public class BaseTest {

    public static RequestSpecification requestSpec;

    @BeforeSuite
    public void setup(){

        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        requestSpec = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .addHeader("Accept", "application/json")
                .build();

    }
}

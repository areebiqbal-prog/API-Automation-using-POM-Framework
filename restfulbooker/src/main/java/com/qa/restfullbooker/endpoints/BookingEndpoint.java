package com.qa.restfullbooker.endpoints;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import com.qa.restfullbooker.base.BaseTest;

public class BookingEndpoint extends BaseTest{
     public static Response getBookingDetail(){

        return 
        given()
          .spec(requestSpec)
        .when()
          .get("/booking");
    }

      public static Response getSpecificBookingDetail(String BookingID){

        return 
        given()
          .spec(requestSpec)
          .pathParam("id", BookingID)
        .when()
          .get("/booking/{id}");
    }

     public static Response getBookingDetailByName(String firstname, String lastname){

        return 
        given()
          .spec(requestSpec)
          .queryParam("firstname",firstname)
          .queryParam("lastname", lastname)
        .when()
          .get("/booking");
    }
}

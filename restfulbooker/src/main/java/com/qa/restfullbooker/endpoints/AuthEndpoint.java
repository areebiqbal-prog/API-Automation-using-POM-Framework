package com.qa.restfullbooker.endpoints;

import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import com.qa.restfullbooker.base.BaseTest;
import com.qa.restfullbooker.payload.AuthPayload;

public class AuthEndpoint extends BaseTest {
    
    public static Response CreateToken(String user, String pass){

        AuthPayload authData = new AuthPayload(user, pass);

        return 
        given()
          .spec(requestSpec)
          .body(authData)
        .when()
          .post("/auth");
    }
}

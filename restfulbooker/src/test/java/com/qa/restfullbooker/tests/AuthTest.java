package com.qa.restfullbooker.tests;

import com.qa.restfullbooker.base.BaseTest;
import com.qa.restfullbooker.endpoints.AuthEndpoint;
import com.qa.restfullbooker.utils.JsonReader;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.qa.restfullbooker.utils.Listener.class)
public class AuthTest extends BaseTest {

    @Test
    public void testGenerateToken() {

        String user = JsonReader.getTestData("authData").get("username").asText();
        String pass = JsonReader.getTestData("authData").get("password").asText();

        System.out.println("DEBUG: Reading from JSON - User: " + user);
        
        // API call ki (Documentation ke mutabiq username: admin, password: password123)
        Response response = AuthEndpoint.CreateToken(user,pass);

        // Status code check karein
        Assert.assertEquals(response.getStatusCode(), 200, "Status code not match!");

        // Token check karein
        String token = response.jsonPath().getString("token");
        System.out.println("DEBUG: Token generated is: " + token);

        Assert.assertNotNull(token, "Token generated: ");
    }
}
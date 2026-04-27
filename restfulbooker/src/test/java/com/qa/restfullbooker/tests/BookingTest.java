package com.qa.restfullbooker.tests;

import com.qa.restfullbooker.base.BaseTest;
import com.qa.restfullbooker.endpoints.BookingEndpoint;
import com.qa.restfullbooker.utils.JsonReader;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.qa.restfullbooker.utils.Listener.class)
public class BookingTest extends BaseTest {
    
    @Test
    public void getBookedDetail(){

        Response response = BookingEndpoint.getBookingDetail();

        String Detail = response.asPrettyString();
        System.out.println("DEBUG: All Booking Details is: " + Detail);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code is not matched!");
    }
    @Test
    public void getdetailbyid(){

        String ID = JsonReader.getTestData("BookingData").get("id").asText();
        Response response = BookingEndpoint.getSpecificBookingDetail(ID);

        String Detail = response.asPrettyString();
        System.out.println("DEBUG: All Booking Details is: " + Detail);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code is not matched!");
    }

    @Test
    public void  getDetailbyname(){
        String firstname = JsonReader.getTestData("BookingbyName").get("firstname").asText();   
        String lastname = JsonReader.getTestData("BookingbyName").get("lastname").asText();

        Response response = BookingEndpoint.getBookingDetailByName(firstname, lastname);

        String Detail = response.asPrettyString();
        System.out.println("user info :" + Detail);

        Assert.assertEquals(response.getStatusCode(), 200, "Status code is not matched!");
    }
}

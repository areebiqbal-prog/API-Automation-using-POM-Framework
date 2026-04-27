package com.qa.restfullbooker.payload;

public class BookingPayload {

    private String ID;
    private String firstname;
    private String lastname;

    public BookingPayload(String ID, String firstname, String lastname) {
      this.ID = ID;
      this.firstname = firstname;
      this.lastname = lastname;
    }


    public String getBookingID() { return ID; }
    public void setBookingID(String ID) { this.ID = ID; }

    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }

    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
  
}

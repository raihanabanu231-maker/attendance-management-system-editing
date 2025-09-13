package com.janaeswar.AMS.Model;

public class Request {

    private String id;
    private String phoneNumber;
    private String otp;

    public Request() {
    }

    public Request(String id, String phoneNumber, String otp) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.otp = otp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}

package com.janaeswar.AMS.Model;

public class Agency {

    private String id;
    private String agencyName;
    private String email;
    private String phoneNumber;
    private String address;

    public Agency() {
    }

    public Agency(String id, String agencyName, String email, String phoneNumber, String address) {
        this.id = id;
        this.agencyName = agencyName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAgencyName() {
        return agencyName;
    }

    public void setAgencyName(String agencyName) {
        this.agencyName = agencyName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

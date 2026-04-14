package com.sovanroth.porfolio.feature.personalinfo.dtos.InfoResponse;

import com.sovanroth.porfolio.util.AppGlobalUtil;

import java.time.LocalDate;

public class InfoResponse {

    private String address;
    private String dob;
    private String firstName;
    private String lastName;
    private String fullName;

    public InfoResponse(String address, String dob, String firstName, String lastName) {
        this.address = address;
        this.dob = dob;
        this.firstName = firstName;
        this.lastName = lastName;
        this.fullName = lastName + " " + firstName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
package com.example.ordermanagement.entity;

public class CustomerDetails {
    private Long id;
    private Long customerId;
    private String address;
    private String myNumber;
    private String birthday;

    public CustomerDetails() {
    }

    public CustomerDetails(Long id, Long customerId, String address, String myNumber, String birthday) {
        this.id = id;
        this.customerId = customerId;
        this.address = address;
        this.myNumber = myNumber;
        this.birthday = birthday;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMyNumber() {
        return myNumber;
    }

    public void setMyNumber(String myNumber) {
        this.myNumber = myNumber;
    }

    public String getBirthday() {
        return birthday;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }
}

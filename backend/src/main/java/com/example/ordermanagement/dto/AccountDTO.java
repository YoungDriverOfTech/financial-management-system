package com.example.ordermanagement.dto;


import java.math.BigDecimal;

public class AccountDTO {
    private Long customerId;
    private String name;
    private String email;
    private String phone;
    private Long customerDetailsId;
    private String address;
    private String myNumber;
    private String birthday;
    private Long accountId;
    private String accountNumber;
    private String createdAt;
    private String accountType;
    private BigDecimal balance;

    public AccountDTO() {
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public AccountDTO(Long customerId, String name, String email, String phone,
                      Long customerDetailsId, String address, String myNumber,
                      String birthday, Long accountId, String accountNumber,
                      String createdAt, String accountType, BigDecimal balance) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.customerDetailsId = customerDetailsId;
        this.address = address;
        this.myNumber = myNumber;
        this.birthday = birthday;
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.createdAt = createdAt;
        this.accountType = accountType;
        this.balance = balance;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getCustomerDetailsId() {
        return customerDetailsId;
    }

    public void setCustomerDetailsId(Long customerDetailsId) {
        this.customerDetailsId = customerDetailsId;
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

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
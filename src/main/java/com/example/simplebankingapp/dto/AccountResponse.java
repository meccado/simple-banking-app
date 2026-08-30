package com.example.simplebankingapp.dto;

import java.math.BigDecimal;

public class AccountResponse {

    private Long id;
    private String accountHolderName;
    private BigDecimal balance;

    public AccountResponse() {
    }

    public AccountResponse(Long id, String accountHolderName, BigDecimal balance) {
        this.id = id;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}

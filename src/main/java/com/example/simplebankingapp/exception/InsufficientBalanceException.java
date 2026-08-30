package com.example.simplebankingapp.exception;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(Long accountId) {
        super("Account " + accountId + " does not have enough balance for this withdrawal");
    }
}

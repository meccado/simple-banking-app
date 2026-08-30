package com.example.simplebankingapp.controller;

import com.example.simplebankingapp.dto.AccountRequest;
import com.example.simplebankingapp.dto.AccountResponse;
import com.example.simplebankingapp.dto.BalanceResponse;
import com.example.simplebankingapp.dto.TransactionRequest;
import com.example.simplebankingapp.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountResponse openAccount(@Valid @RequestBody AccountRequest request) {
        return accountService.openAccount(request);
    }

    @GetMapping("/{accountId}/balance")
    public BalanceResponse getBalance(@PathVariable Long accountId) {
        return new BalanceResponse(accountId, accountService.getBalance(accountId));
    }

    @PostMapping("/{accountId}/deposit")
    public AccountResponse deposit(@PathVariable Long accountId, @Valid @RequestBody TransactionRequest request) {
        return accountService.deposit(accountId, request.getAmount());
    }

    @PostMapping("/{accountId}/withdraw")
    public AccountResponse withdraw(@PathVariable Long accountId, @Valid @RequestBody TransactionRequest request) {
        return accountService.withdraw(accountId, request.getAmount());
    }
}

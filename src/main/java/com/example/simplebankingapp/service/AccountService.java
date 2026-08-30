package com.example.simplebankingapp.service;

import com.example.simplebankingapp.dto.AccountRequest;
import com.example.simplebankingapp.dto.AccountResponse;
import com.example.simplebankingapp.exception.AccountNotFoundException;
import com.example.simplebankingapp.exception.InsufficientBalanceException;
import com.example.simplebankingapp.model.Account;
import com.example.simplebankingapp.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public AccountResponse openAccount(AccountRequest request) {
        Account account = new Account(request.getAccountHolderName(), request.getInitialBalance());
        Account saved = accountRepository.save(account);
        return toResponse(saved);
    }

    public BigDecimal getBalance(Long accountId) {
        return findAccountOrThrow(accountId).getBalance();
    }

    public AccountResponse deposit(Long accountId, BigDecimal amount) {
        Account account = findAccountOrThrow(accountId);
        account.setBalance(account.getBalance().add(amount));
        return toResponse(accountRepository.save(account));
    }

    public AccountResponse withdraw(Long accountId, BigDecimal amount) {
        Account account = findAccountOrThrow(accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException(accountId);
        }
        account.setBalance(account.getBalance().subtract(amount));
        return toResponse(accountRepository.save(account));
    }

    private Account findAccountOrThrow(Long accountId) {
        return accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException(accountId));
    }

    private AccountResponse toResponse(Account account) {
        return new AccountResponse(account.getId(), account.getAccountHolderName(), account.getBalance());
    }
}

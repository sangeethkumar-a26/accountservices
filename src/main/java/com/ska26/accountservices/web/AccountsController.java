package com.ska26.accountservices.web;

import com.ska26.accountservices.model.Accounts;
import com.ska26.accountservices.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("v1/accounts")
public class AccountsController {

    private final AccountService accountService;

    public AccountsController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Accounts> getAccountById(@PathVariable("id") Long accountId) {
        Optional<Accounts> accountsResponse = accountService.getAccountById(accountId);
        return accountsResponse.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<Accounts>> getAllAccounts() {
        List<Accounts> accountsList = accountService.getAllAccounts();
        return ResponseEntity.ok(accountsList);
    }

    @PostMapping
    public ResponseEntity<Accounts> createAccount(@RequestBody Accounts accounts) {
        Accounts savedAccount = accountService.save(accounts);
        return ResponseEntity.ok(savedAccount);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(@PathVariable("id") Long accountId) {
        Optional<Accounts> accountsResponse = accountService.getAccountById(accountId);
        if (accountsResponse.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        accountService.deleteById(accountId); // actual delete
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Accounts> patchAccount(@PathVariable("id") Long accountId,
                                                 @RequestBody Accounts partialUpdate) {
        Optional<Accounts> existingOpt = accountService.getAccountById(accountId);

        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Accounts existing = existingOpt.get();

        if (partialUpdate.getAccountName() != null) {
            existing.setAccountName(partialUpdate.getAccountName());
        }
        if (partialUpdate.getBusinessName() != null) {
            existing.setBusinessName(partialUpdate.getBusinessName());
        }
        if (partialUpdate.getEmail() != null) {
            existing.setEmail(partialUpdate.getEmail());
        }
        if (partialUpdate.getAccountType() != null) {
            existing.setAccountType(partialUpdate.getAccountType());
        }
        if (partialUpdate.getStatus() != null) {
            existing.setStatus(partialUpdate.getStatus());
        }
        if (partialUpdate.getUpdatedAt() != null) {
            existing.setUpdatedAt(partialUpdate.getUpdatedAt());
        }

        Accounts updated = accountService.save(existing);
        return ResponseEntity.ok(updated);
    }
}
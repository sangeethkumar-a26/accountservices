package com.ska26.accountservices.service;

import com.ska26.accountservices.entity.AccountsEntity;
import com.ska26.accountservices.model.Accounts;

import java.util.List;
import java.util.Optional;

public interface AccountService {

    Optional<Accounts> getAccountById(Long id);

    List<Accounts> getAllAccounts();

    Accounts save(Accounts accounts);

    void deleteById(Long id);
}
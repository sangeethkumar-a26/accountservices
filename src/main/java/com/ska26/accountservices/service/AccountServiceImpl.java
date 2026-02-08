package com.ska26.accountservices.service;

import com.ska26.accountservices.entity.AccountsEntity;
import com.ska26.accountservices.mapper.AccountsMapper;
import com.ska26.accountservices.model.Accounts;
import com.ska26.accountservices.repository.AccountsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountsRepository accountsRepository;

    public AccountServiceImpl(AccountsRepository accountsRepository) {
        this.accountsRepository = accountsRepository;
    }

    @Override
    public Optional<Accounts> getAccountById(Long id) {
        return accountsRepository.findById(id)
                .map(AccountsMapper::mapToModel);
    }

    @Override
    public List<Accounts> getAllAccounts() {
        return accountsRepository.findAll()
                .stream()
                .map(AccountsMapper::mapToModel)
                .collect(Collectors.toList());
    }

    @Override
    public Accounts save(Accounts accounts) {
        AccountsEntity accountsEntityToSave = AccountsMapper.mapToEntity(accounts);
        AccountsEntity saved = accountsRepository.save(accountsEntityToSave);
        return AccountsMapper.mapToModel(saved);
    }

    @Override
    public void deleteById(Long id) {
        accountsRepository.deleteById(id);
    }
}
package com.ska26.accountservices.service;

import com.ska26.accountservices.entity.AccountsEntity;
import com.ska26.accountservices.entity.AccountsPropertiesEntity;
import com.ska26.accountservices.mapper.AccountsPropertiesMapper;
import com.ska26.accountservices.model.AccountsProperties;
import com.ska26.accountservices.repository.AccountsRepository;
import com.ska26.accountservices.repository.AccountsPropertiesRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AccountsPropertiesServiceImpl implements AccountsPropertiesService {

    private final AccountsPropertiesRepository propertiesRepository;
    private final AccountsRepository accountsRepository;

    public AccountsPropertiesServiceImpl(AccountsPropertiesRepository propertiesRepository,
                                         AccountsRepository accountsRepository) {
        this.propertiesRepository = propertiesRepository;
        this.accountsRepository = accountsRepository;
    }

    @Override
    public List<AccountsProperties> getAllPropertiesByAccountId(Long accountId) {
        return propertiesRepository.findByAccount_AccountId(accountId)
                .stream()
                .map(AccountsPropertiesMapper::mapToModel)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<AccountsProperties> getPropertyByAccountId(Long accountId, Long propertyId) {
        return propertiesRepository.findByAccount_AccountIdAndPropertyId(accountId, propertyId)
                .map(AccountsPropertiesMapper::mapToModel);
    }

    @Override
    public AccountsProperties savePropertyForAccount(Long accountId, AccountsProperties property) {
        AccountsEntity account = accountsRepository.findById(accountId)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with id: " + accountId));

        AccountsPropertiesEntity entity = AccountsPropertiesMapper.mapToEntity(property);
        entity.setAccount(account);

        AccountsPropertiesEntity saved = propertiesRepository.save(entity);
        return AccountsPropertiesMapper.mapToModel(saved);
    }

    @Override
    public Optional<AccountsProperties> updatePropertyForAccount(Long accountId, Long propertyId, AccountsProperties partialUpdate) {
        Optional<AccountsPropertiesEntity> existingOpt = propertiesRepository.findByAccount_AccountIdAndPropertyId(accountId, propertyId);

        if (existingOpt.isEmpty()) {
            return Optional.empty();
        }

        AccountsPropertiesEntity existing = existingOpt.get();

        if (partialUpdate.getName() != null) {
            existing.setName(partialUpdate.getName());
        }
        if (partialUpdate.getValue() != null) {
            existing.setValue(partialUpdate.getValue());
        }

        AccountsPropertiesEntity updated = propertiesRepository.save(existing);
        return Optional.of(AccountsPropertiesMapper.mapToModel(updated));
    }

    @Override
    public boolean deletePropertyForAccount(Long accountId, Long propertyId) {
        Optional<AccountsPropertiesEntity> existingOpt = propertiesRepository.findByAccount_AccountIdAndPropertyId(accountId, propertyId);

        if (existingOpt.isEmpty()) {
            return false;
        }

        propertiesRepository.delete(existingOpt.get());
        return true;
    }
}
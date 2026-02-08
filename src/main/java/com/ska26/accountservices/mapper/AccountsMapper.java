package com.ska26.accountservices.mapper;

import com.ska26.accountservices.entity.AccountsEntity;
import com.ska26.accountservices.entity.AccountsPropertiesEntity;
import com.ska26.accountservices.model.Accounts;
import com.ska26.accountservices.model.AccountsProperties;

import java.util.List;
import java.util.stream.Collectors;

public final class AccountsMapper {

    private AccountsMapper() {
    }

    public static Accounts mapToModel(AccountsEntity entity) {
        if (entity == null) {
            return null;
        }

        Accounts model = new Accounts();
        model.setAccountId(entity.getAccountId());
        model.setAccountName(entity.getAccountName());
        model.setBusinessName(entity.getBusinessName());
        model.setEmail(entity.getEmail());
        model.setAccountType(entity.getAccountType());
        model.setStatus(entity.getStatus());
        model.setCreatedAt(entity.getCreatedAt());
        model.setUpdatedAt(entity.getUpdatedAt());

        if (entity.getProperties() != null) {
            List<AccountsProperties> properties = entity.getProperties().stream()
                    .map(AccountsPropertiesMapper::mapToModel)
                    .collect(Collectors.toList());
            model.setProperties(properties);
        }

        return model;
    }

    public static AccountsEntity mapToEntity(Accounts model) {
        if (model == null) {
            return null;
        }

        AccountsEntity entity = new AccountsEntity();
        entity.setAccountId(model.getAccountId());
        entity.setAccountName(model.getAccountName());
        entity.setBusinessName(model.getBusinessName());
        entity.setEmail(model.getEmail());
        entity.setAccountType(model.getAccountType());
        entity.setStatus(model.getStatus());
        entity.setCreatedAt(model.getCreatedAt());
        entity.setUpdatedAt(model.getUpdatedAt());

        if (model.getProperties() != null) {
            List<AccountsPropertiesEntity> properties = model.getProperties().stream()
                    .map(prop -> toEntityProperty(prop, entity)) // ensure parent is set
                    .collect(Collectors.toList());
            entity.setProperties(properties);
        }

        return entity;
    }

    public static AccountsPropertiesEntity toEntityProperty(AccountsProperties model, AccountsEntity parent) {
        if (model == null) {
            return null;
        }

        AccountsPropertiesEntity entity = new AccountsPropertiesEntity();
        entity.setPropertyId(model.getPropertyId());
        entity.setName(model.getName());
        entity.setValue(model.getValue());
        entity.setAccount(parent); // critical for cascade save
        return entity;
    }
}
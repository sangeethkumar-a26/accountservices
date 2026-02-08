package com.ska26.accountservices.mapper;

import com.ska26.accountservices.entity.AccountsPropertiesEntity;
import com.ska26.accountservices.model.AccountsProperties;

public final class AccountsPropertiesMapper {

    private AccountsPropertiesMapper() {
        // Utility class
    }

    public static AccountsProperties mapToModel(AccountsPropertiesEntity entity) {
        if (entity == null) {
            return null;
        }
        return new AccountsProperties(
                entity.getPropertyId(),
                entity.getName(),
                entity.getValue()
        );
    }

    public static AccountsPropertiesEntity mapToEntity(AccountsProperties model) {
        if (model == null) {
            return null;
        }
        AccountsPropertiesEntity entity = new AccountsPropertiesEntity();
        entity.setPropertyId(model.getPropertyId());
        entity.setName(model.getName());
        entity.setValue(model.getValue());
        return entity;
    }
}
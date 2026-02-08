package com.ska26.accountservices.service;

import com.ska26.accountservices.model.AccountsProperties;
import java.util.List;
import java.util.Optional;

public interface AccountsPropertiesService {

    List<AccountsProperties> getAllPropertiesByAccountId(Long accountId);

    Optional<AccountsProperties> getPropertyByAccountId(Long accountId, Long propertyId);

    AccountsProperties savePropertyForAccount(Long accountId, AccountsProperties property);

    Optional<AccountsProperties> updatePropertyForAccount(Long accountId, Long propertyId, AccountsProperties partialUpdate);

    boolean deletePropertyForAccount(Long accountId, Long propertyId);
}

package com.ska26.accountservices.repository;

import com.ska26.accountservices.entity.AccountsPropertiesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountsPropertiesRepository extends JpaRepository<AccountsPropertiesEntity,Long> {

    List<AccountsPropertiesEntity> findByAccount_AccountId(Long accountId);

    Optional<AccountsPropertiesEntity> findByAccount_AccountIdAndPropertyId(Long accountId, Long propertyId);
}

package com.ska26.accountservices.web;

import com.ska26.accountservices.model.AccountsProperties;
import com.ska26.accountservices.service.AccountsPropertiesService;
import com.ska26.accountservices.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("v1/accounts/{accountId}/properties")
public class AccountsPropertiesController {

    private final AccountsPropertiesService accountsPropertiesService;
    private final AccountService accountService;

    public AccountsPropertiesController(AccountsPropertiesService propertiesService,
                                        AccountService accountService) {
        this.accountsPropertiesService = propertiesService;
        this.accountService = accountService;
    }

    @GetMapping
    public ResponseEntity<List<AccountsProperties>> getAllProperties(@PathVariable Long accountId) {
        List<AccountsProperties> properties = accountsPropertiesService.getAllPropertiesByAccountId(accountId);
        return ResponseEntity.ok(properties);
    }

    @GetMapping("/{propertyId}")
    public ResponseEntity<AccountsProperties> getPropertyById(@PathVariable Long accountId,
                                                              @PathVariable Long propertyId) {
        Optional<AccountsProperties> property = accountsPropertiesService.getPropertyByAccountId(accountId, propertyId);
        return property.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AccountsProperties> createProperty(@PathVariable Long accountId,
                                                             @RequestBody AccountsProperties property) {
        AccountsProperties saved = accountsPropertiesService.savePropertyForAccount(accountId, property);
        return ResponseEntity.ok(saved);
    }

    @PatchMapping("/{propertyId}")
    public ResponseEntity<AccountsProperties> patchProperty(@PathVariable Long accountId,
                                                            @PathVariable Long propertyId,
                                                            @RequestBody AccountsProperties partialUpdate) {
        Optional<AccountsProperties> updated = accountsPropertiesService.updatePropertyForAccount(accountId, propertyId, partialUpdate);
        return updated.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{propertyId}")
    public ResponseEntity<Void> deleteProperty(@PathVariable Long accountId,
                                               @PathVariable Long propertyId) {
        boolean deleted = accountsPropertiesService.deletePropertyForAccount(accountId, propertyId);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
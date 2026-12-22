package com.example.payments;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AccountController {

    private final AccountRepository accounts;

    public AccountController(AccountRepository accounts) {
        this.accounts = accounts;
    }

    // Used by the mobile and internet banking channels before a transfer is shown for confirmation.
    @GetMapping("/accounts/lookup")
    public List<Map<String, Object>> lookup(@RequestParam("accountId") String accountId) {
        return accounts.findByAccountId(accountId);
    }

    @GetMapping("/accounts/{accountId}/limits")
    public List<Map<String, Object>> limits(@PathVariable("accountId") String accountId) {
        return accounts.findLimits(accountId);
    }
}

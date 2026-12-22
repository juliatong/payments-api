package com.example.payments;

import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AccountRepository {

    private final JdbcTemplate jdbc;

    public AccountRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Map<String, Object>> findByAccountId(String accountId) {
        return jdbc.queryForList(
                "SELECT account_id, holder_name, status FROM accounts WHERE account_id = '" + accountId + "'");
    }

    public List<Map<String, Object>> findLimits(String accountId) {
        return jdbc.queryForList(
                "SELECT channel, daily_limit FROM transfer_limits WHERE account_id = ?", accountId);
    }
}

package com.example.payments;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

class AccountRepositoryTest {

    private JdbcTemplate jdbc;
    private AccountRepository repository;

    @BeforeEach
    void setUp() {
        DriverManagerDataSource ds = new DriverManagerDataSource("jdbc:h2:mem:payments;DB_CLOSE_DELAY=-1", "sa", "");
        jdbc = new JdbcTemplate(ds);
        jdbc.execute("DROP ALL OBJECTS");
        jdbc.execute("CREATE TABLE accounts (account_id VARCHAR(20), holder_name VARCHAR(100), status VARCHAR(10))");
        jdbc.execute("CREATE TABLE transfer_limits (account_id VARCHAR(20), channel VARCHAR(20), daily_limit DECIMAL(12,2))");
        jdbc.update("INSERT INTO accounts VALUES ('0011223344', 'Tan Wei Ling', 'ACTIVE')");
        jdbc.update("INSERT INTO accounts VALUES ('0099887766', 'Rahman Ismail', 'CLOSED')");
        jdbc.update("INSERT INTO accounts VALUES (?, ?, ?)", "acct'42", "Test Holder", "ACTIVE");
        jdbc.update("INSERT INTO transfer_limits VALUES ('0011223344', 'MOBILE', 5000.00)");
        jdbc.update("INSERT INTO transfer_limits VALUES ('0011223344', 'INTERNET', 20000.00)");
        repository = new AccountRepository(jdbc);
    }

    @Test
    void usesPatchedH2Version() {
        String version = jdbc.queryForObject("SELECT H2VERSION()", String.class);
        assertThat(Runtime.Version.parse(version)).isGreaterThanOrEqualTo(Runtime.Version.parse("2.2.220"));
    }

    @Test
    void findsAnAccountById() {
        List<Map<String, Object>> rows = repository.findByAccountId("0011223344");
        assertThat(rows).hasSize(1);
        assertThat(rows.get(0).get("HOLDER_NAME")).isEqualTo("Tan Wei Ling");
    }

    @Test
    void unknownAccountReturnsNothing() {
        assertThat(repository.findByAccountId("0000000000")).isEmpty();
    }

    @Test
    void findsAnAccountWithAnApostropheInItsId() {
        List<Map<String, Object>> rows = repository.findByAccountId("acct'42");
        assertThat(rows).hasSize(1);
        assertThat(rows.get(0).get("ACCOUNT_ID")).isEqualTo("acct'42");
    }

    @Test
    void returnsLimitsPerChannel() {
        assertThat(repository.findLimits("0011223344")).hasSize(2);
    }
}

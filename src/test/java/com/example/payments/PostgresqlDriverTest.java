package com.example.payments;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.junit.jupiter.api.Test;

class PostgresqlDriverTest {

    @Test
    void loadsPatchedDriverForPostgresqlUrls() throws SQLException {
        Driver driver = DriverManager.getDriver("jdbc:postgresql:payments");

        assertThat(driver.getClass().getPackage().getImplementationVersion())
                .isEqualTo("42.7.15");
    }
}

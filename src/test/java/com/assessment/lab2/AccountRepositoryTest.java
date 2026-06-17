package com.assessment.lab2;

import com.assessment.lab2.exception.DataAccessException;
import com.assessment.lab2.service.AccountRepository;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

class AccountRepositoryTest {

    @Test
    void shouldWrapSQLExceptionAsCause() {

        AccountRepository repo = new AccountRepository();

        DataAccessException ex =
                assertThrows(
                        DataAccessException.class,
                        () -> repo.readBalance("TX-001")
                );

        assertNotNull(ex.getCause());
        assertTrue(ex.getCause() instanceof SQLException);
    }
}
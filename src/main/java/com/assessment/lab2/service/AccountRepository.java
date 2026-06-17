package com.assessment.lab2.service;

import com.assessment.lab2.exception.DataAccessException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.sql.SQLException;

public class AccountRepository {

    private static final Logger log =
            LoggerFactory.getLogger(AccountRepository.class);

    public double readBalance(String accountId) {

        MDC.put("transactionId", accountId);

        try {
            // simulate low-level DB failure
            throw new SQLException("Database not reachable");
        } catch (SQLException e) {

            log.error("Failed to read balance", e);

            throw new DataAccessException(
                    "Unable to read account balance for " + accountId,
                    e
            );
        } finally {
            MDC.clear();
        }
    }
}
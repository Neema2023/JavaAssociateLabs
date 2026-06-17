package com.assessment.lab2.service;

import com.assessment.lab2.exception.FraudDetectedException;
import com.assessment.lab2.exception.InsufficientFundsException;
import com.assessment.lab2.exception.TransactionException;
import com.assessment.lab2.model.Account;

public class TransactionService {

    public void transfer(
            Account from,
            Account to,
            double amount
    ) throws TransactionException {

        // basic validation
        if (amount <= 0) {
            throw new TransactionException(
                    "Invalid transfer amount: " + amount,
                    "ERR_INVALID_AMOUNT"
            );
        }

        // fraud rule (simple demo rule)
        if (amount > 10_000) {
            throw new FraudDetectedException(from.getId());
        }

        // insufficient funds check
        if (from.getBalance() < amount) {
            throw new InsufficientFundsException(from.getId());
        }

        // perform transfer
        from.debit(amount);
        to.credit(amount);
    }
}
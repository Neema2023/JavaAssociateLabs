package com.assessment.lab2.exception;

public class InsufficientFundsException extends TransactionException {

    public InsufficientFundsException(String accountId) {
        super(
                "Insufficient funds for account: " + accountId,
                "ERR_INSUFFICIENT_FUNDS"
        );
    }
}
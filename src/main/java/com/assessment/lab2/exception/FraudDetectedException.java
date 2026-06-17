package com.assessment.lab2.exception;

public class FraudDetectedException extends TransactionException {

    public FraudDetectedException(String accountId) {
        super(
                "Fraud detected on account: " + accountId,
                "ERR_FRAUD_DETECTED"
        );
    }
}
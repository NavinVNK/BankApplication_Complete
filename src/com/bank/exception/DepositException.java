package com.bank.exception;

/**
 * Base exception for fixed deposit errors.
 */
public class DepositException extends BankException {

    public DepositException(String message) {
        super(message);
    }
}


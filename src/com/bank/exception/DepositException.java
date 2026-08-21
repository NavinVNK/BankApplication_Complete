package com.bank.exception;

/**
 * Exception for fixed deposit errors.
 */
public class DepositException extends BankException {

    public DepositException(String message) {
        super(message);
    }
}


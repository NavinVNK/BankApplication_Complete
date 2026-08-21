package com.bank.exception;

/**
 *  Base exception for customer-related errors.
 */
public class CustomerException extends BankException {

    public CustomerException(String message) {
        super(message);
    }
}


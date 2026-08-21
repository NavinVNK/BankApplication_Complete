package com.bank.exception;

/**
 *  Base exception for account-related errors.
 */
public class AccountException extends BankException {

    public AccountException(String message) {
        super(message);
    }

    public AccountException(String message,
                            Throwable cause) {
        super(message, cause);
    }
}


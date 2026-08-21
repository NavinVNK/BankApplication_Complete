package com.bank.exception;
/**
 *  AccountNotFoundException exception for account-related errors.
 */
public class AccountNotFoundException
        extends AccountException {

    public AccountNotFoundException(long accountNumber) {

        super("Account not found : " + accountNumber);
    }
}


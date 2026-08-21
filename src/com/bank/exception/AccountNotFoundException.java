package com.bank.exception;

public class AccountNotFoundException
        extends AccountException {

    public AccountNotFoundException(long accountNumber) {

        super("Account not found : " + accountNumber);
    }
}


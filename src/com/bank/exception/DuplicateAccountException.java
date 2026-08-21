package com.bank.exception;

public class DuplicateAccountException
        extends AccountException {

    public DuplicateAccountException(long accountNumber) {

        super("Account already exists : " + accountNumber);
    }
}


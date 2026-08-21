package com.bank.exception;
/**
 *  Exception for duplicate-account.
 */
public class DuplicateAccountException
        extends AccountException {

    public DuplicateAccountException(long accountNumber) {

        super("Account already exists : " + accountNumber);
    }
}


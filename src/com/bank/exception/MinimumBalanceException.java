package com.bank.exception;

public class MinimumBalanceException
        extends AccountException {

    public MinimumBalanceException() {

        super("Minimum balance must be maintained.");
    }
}


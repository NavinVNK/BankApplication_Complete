package com.bank.exception;

public class OverdraftLimitExceededException
        extends AccountException {

    public OverdraftLimitExceededException() {

        super("Overdraft limit exceeded.");
    }
}


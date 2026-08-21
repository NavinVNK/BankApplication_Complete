package com.bank.exception;
/**
 *  Thrown when Overdraft amount exceeded 
 */
public class OverdraftLimitExceededException
        extends AccountException {

    public OverdraftLimitExceededException() {

        super("Overdraft limit exceeded.");
    }
}


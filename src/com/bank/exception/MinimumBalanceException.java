package com.bank.exception;
/**
 *  Thrown when Minimum balance not maintained 
 */
public class MinimumBalanceException
        extends AccountException {

    public MinimumBalanceException() {

        super("Minimum balance must be maintained.");
    }
}


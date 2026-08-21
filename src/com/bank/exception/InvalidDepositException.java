package com.bank.exception;

public class InvalidDepositException
        extends DepositException {

    public InvalidDepositException() {

        super("Invalid fixed deposit details.");
    }
}


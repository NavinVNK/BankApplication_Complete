package com.bank.exception;

public class InvalidAmountException
        extends AccountException {

    public InvalidAmountException(double amount) {

        super("Invalid transaction amount : " + amount);
    }
}


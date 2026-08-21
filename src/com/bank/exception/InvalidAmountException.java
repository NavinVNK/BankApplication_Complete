package com.bank.exception;
/**
 *  Thrown when Invalid transaction amount entered 
 */
public class InvalidAmountException
        extends AccountException {

    public InvalidAmountException(double amount) {

        super("Invalid transaction amount : " + amount);
    }
}


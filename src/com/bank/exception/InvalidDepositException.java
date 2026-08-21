package com.bank.exception;
/**
 *  Thrown when Invalid Deposit amount is entered 
 */
public class InvalidDepositException
        extends DepositException {

    public InvalidDepositException() {

        super("Invalid fixed deposit details.");
    }
}


package com.bank.exception;

/**
 *  Thrown when withdrawal exceeds available balance.
 */
public class InsufficientBalanceException
        extends AccountException {

    public InsufficientBalanceException() {

        super("Insufficient account balance.");
    }

    public InsufficientBalanceException(double balance,
                                        double amount) {

        super(String.format(
                "Withdrawal of %.2f failed. Available balance is %.2f.",
                amount,
                balance));
    }
}


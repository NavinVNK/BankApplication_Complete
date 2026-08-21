package com.bank.exception;

public class CustomerNotFoundException
        extends CustomerException {

    public CustomerNotFoundException(int customerId) {

        super("Customer not found : " + customerId);
    }
}


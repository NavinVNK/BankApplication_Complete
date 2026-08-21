package com.bank.exception;
/**
 *  Exception for customer-related errors.
 */
public class CustomerNotFoundException
        extends CustomerException {

    public CustomerNotFoundException(int customerId) {

        super("Customer not found : " + customerId);
    }
}


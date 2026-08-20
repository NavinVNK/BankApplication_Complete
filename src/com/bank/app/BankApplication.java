package com.bank.app;

import com.bank.model.Address;
import com.bank.model.Person;

/**
 * Class Name : BankApplication
 * 
 * Responsibility:
 * Serves as the entry point for the application to demonstrate 
 * the composition relationship between Person and Address.
 */
public class BankApplication {

    public static void main(String[] args) {
        
        // 1. Create the Address object (Part)
        Address sampleAddress = new Address(
            123, 
            "Vinayaga Nagar", 
            "Sankar Nagar", 
            "Tirunelveli", 
            627357
        );

        // 2. Create the Person object, injecting the Address (Whole owns the Part)
        Person sampleCustomer = new Person(
            1001, 
            "John", 
            "Doe", 
            30, 
            "+1-555-0199", 
            "john.doe@example.com", 
            sampleAddress
        );

        // 3. Display the sample values using the implicit toString() method
        System.out.println("=== Bank Customer Details (Composition Demo) ===");
        System.out.println(sampleCustomer);
    }
}


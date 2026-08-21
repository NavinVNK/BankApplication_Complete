package com.bank.app;

import com.bank.model.Address;
import com.bank.model.Person;
import com.bank.model.Account;
import com.bank.model.SavingsAccount;
import com.bank.model.FixedDeposit;
import com.bank.exception.DepositException;

/**
 * Class Name : BankApplication
 * 
 * Responsibility:
 * Demonstrates the non-owning association relationship between a FixedDeposit 
 * and a linked Bank Account alongside standard banking workflows.
 */
public class BankApplication {

    public static void main(String[] args) {
        System.out.println("====== BANKING APPLICATION & FIXED DEPOSIT DEMO ======\n");

        // 1. Initial Setup (Composition: Person owns Address)
        Address customerAddress = new Address(742, "Evergreen Terrace", "Springfield", "IL", 62704);
        Person customer = new Person(6002, "Bob", "Miller", 35, "+1-555-0182", "bob.miller@example.com", customerAddress);

        System.out.println("--- 1. Linked Customer & Account Context ---");
        // Create a Savings Account which will act as our operational linked account
        // Requires a minimum opening balance of 500.0
        Account operationalAccount = new SavingsAccount(customer, 1000.0);
        System.out.println("Initial State of Operational Account:");
        System.out.println(operationalAccount);
        System.out.println();

        // 2. Instantiate a Fixed Deposit (Association: Collaborates with operationalAccount)
        System.out.println("--- 2. Creating Fixed Deposit ---");
        // Principal: 10,000, Tenure: 3 Years, Interest Rate: 6.5%
        FixedDeposit fd = new FixedDeposit(operationalAccount, 10000.0, 3, 6.5);
        System.out.println(fd);
        System.out.println();

        // 3. Demonstrate Business Methods on the Fixed Deposit
        System.out.println("--- 3. Processing Maturity of Fixed Deposit ---");
        System.out.printf("Maturity Amount to Transfer: %.2f%n", fd.calculateMaturityAmount());
        
        // Execute the cross-class action (Credits maturity amount to linkedAccount via association)
        System.out.println("Executing: fd.creditMaturityAmount()...");
        fd.creditMaturityAmount();
        
        System.out.println("\nPost-Maturity State of the Linked Operational Account:");
        System.out.println(operationalAccount);
        System.out.println();

        // 4. Exception Handling Validation (DepositException)
        System.out.println("--- 4. Validating Rule Violations ---");
        try {
            System.out.println("Attempting to open an FD with a negative principal amount...");
            FixedDeposit invalidFd = new FixedDeposit(operationalAccount, -500.0, 2, 5.0);
        } catch (DepositException e) {
            System.out.println("Caught Expected Core Exception: " + e.getMessage());
        }
    }
}

package com.bank.app;

import com.bank.enums.AccountStatus;
import com.bank.enums.TransactionType;
import com.bank.model.Address;
import com.bank.model.Person;
import com.bank.model.Account;
import com.bank.model.SavingsAccount;
import com.bank.model.CurrentAccount;
import com.bank.model.Transaction;

/**
 * Class Name : BankApplication
 * 
 * Responsibility:
 * Entry point to demonstrate the core banking domain features including 
 * Inheritance, Abstract classes, Enums, Polymorphism, and Transactions.
 */
public class BankApplication {

    public static void main(String[] args) {
        System.out.println("====== BANKING APPLICATION DEMO ======\n");

        // 1. Create Core Setup (Composition: Person owns Address)
        Address customerAddress = new Address(221, "Baker Street", "London", "Greater London", 90210);
        Person customer = new Person(5001, "Alice", "Smith", 28, "+1-555-0143", "alice@example.com", customerAddress);

        System.out.println("--- Customer Profile Created ---");
        customer.displayPerson();
        System.out.println();

        // 2. Demonstrate Savings Account (IS-A Account)
        System.out.println("--- 1. Savings Account Execution ---");
        // Minimum balance required is 500.0
        Account savings = new SavingsAccount(customer, 1000.0); 
        
        savings.credit(500.0); // Balance becomes 1500.0
        System.out.println("After crediting 500.0:");
        System.out.println(savings);

        try {
            // Attempting to withdraw 1200.0 (1500 - 1200 = 300, which drops below MINIMUM_BALANCE of 500)
            System.out.println("Attempting to debit 1200.0...");
            savings.debit(1200.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught Expected Rule Violation: " + e.getMessage());
        }

        // Apply Polymorphic Method Behavior
        double savingsInterest = savings.calculateInterest();
        System.out.printf("Calculated Interest (5%% Rate): %.2f%n", savingsInterest);
        
        // Execute specific action downcasting cleanly if necessary or calling specialized methods
        if (savings instanceof SavingsAccount sa) {
            sa.creditYearlyInterest();
            System.out.println("After applying yearly interest:");
            System.out.println(savings);
        }
        System.out.println();

        // 3. Demonstrate Current Account (IS-A Account with Overdraft Support)
        System.out.println("--- 2. Current Account Execution ---");
        // Overdraft limit defaults to 5000.0
        Account current = new CurrentAccount(customer, 2000.0); 
        
        // Utilizing regular balance + overdraft capability 
        System.out.println("Initial Current Account Details:");
        System.out.println(current);

        System.out.println("Debiting 6000.0 (Utilizing Overdraft limit)...");
        current.debit(6000.0); // Leaves balance at -4000.0, which is within the available balance
        System.out.println(current);
        System.out.println();

        // 4. Demonstrate Standalone Transactions & Enums
        System.out.println("--- 3. Standalone Transaction Log & Enum Verification ---");
        Transaction sampleTx = new Transaction(1500.0, TransactionType.CREDIT, "Salary Direct Deposit");
        System.out.println(sampleTx);

        // Print Status Verification
        System.out.println("Account Enum Status Context Verification:");
        System.out.println("Default Active Status: " + AccountStatus.ACTIVE);
        System.out.println("System Lockout Scenario: " + AccountStatus.BLOCKED);
    }
}

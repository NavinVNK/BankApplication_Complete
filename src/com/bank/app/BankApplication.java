package com.bank.app;

import com.bank.enums.TransactionType;
import com.bank.model.Address;
import com.bank.model.Person;
import com.bank.model.Account;
import com.bank.model.SavingsAccount;
import com.bank.model.CurrentAccount;
import com.bank.model.FixedDeposit;
import com.bank.model.Bank;
import com.bank.model.Transaction;
import com.bank.exception.BankException;

import java.util.Optional;

/**
 * Class Name :  BankApplication
 * 
 * Responsibility:
 * Demonstrates the role of the Bank class as the Aggregate Root.
 * Manages collections of Accounts and Fixed Deposits using Java Streams and Optional API.
 */
public class BankApplication {

    public static void main(String[] args) {
        System.out.println("====== CENTRALIZED BANK AGGREGATE CORE SYSTEM ======\n");

        // 1. Initialize the Central Bank Entity
        Bank regionalBank = new Bank("Apex Global Bank", "AGB-IND-7001");
        System.out.println("--- Initial State of the Bank ---");
        System.out.println(regionalBank);

        // 2. Setup Customer Context Profiles (Composition)
        Address addr1 = new Address(55, "Marine Drive", "Mumbai", "MH", 400021);
        Person customer1 = new Person(7001, "Amit", "Sharma", 32, "+91-9876543210", "amit@example.com", addr1);

        Address addr2 = new Address(101, "MG Road", "Bangalore", "KA", 560001);
        Person customer2 = new Person(7002, "Priya", "Nair", 29, "+91-8765432109", "priya@example.com", addr2);

        // 3. Create Core Operational Account Entities
        Account savingsAccount = new SavingsAccount(customer1, 25000.0); // Minimum 500.0
        Account currentAccount = new CurrentAccount(customer2, 10000.0);

        // 4. Populate Bank Collections (Aggregation via addAccount)
        regionalBank.addAccount(savingsAccount);
        regionalBank.addAccount(currentAccount);

        long savingsAccNum = savingsAccount.getAccountNumber();
        long currentAccNum = currentAccount.getAccountNumber();

        // 5. Create and Add Fixed Deposits to Bank Registry
        FixedDeposit fd1 = new FixedDeposit(savingsAccount, 50000.0, 5, 7.25);
        FixedDeposit fd2 = new FixedDeposit(currentAccount, 150000.0, 1, 6.00);

        regionalBank.addFixedDeposit(fd1);
        regionalBank.addFixedDeposit(fd2);

        System.out.println("\n--- State After Account & Deposit Registrations ---");
        System.out.println(regionalBank);

        // 6. Execute Multi-Account and Deposit Operations
        System.out.println("\n====== RUNNING CUSTOMER OPERATIONS ======");

        // Operation A: Querying and performing operations using findAccount (Java Optional)
        System.out.println("\n[Action] Searching and crediting savings account...");
        Optional<Account> searchResult = regionalBank.findAccount(savingsAccNum);
        
        searchResult.ifPresentOrElse(
            account -> {
                System.out.println("Account Found! Current Balance: " + account.getBalance());
                account.credit(5000.0);
                System.out.println("New Balance post-credit operation: " + account.getBalance());
            },
            () -> System.out.println("Account ID not registered in database.")
        );

        // Operation B: Querying a non-existent account number
        System.out.println("\n[Action] Searching for non-existent dummy account ID 999999...");
        Optional<Account> dummySearch = regionalBank.findAccount(999999L);
        if (dummySearch.isEmpty()) {
            System.out.println("Correctly handled: Target account does not exist in registry.");
        }

        // Operation C: Processing Fixed Deposit Maturities
        System.out.println("\n[Action] Executing maturation transfers on registered bank deposits...");
        regionalBank.getFixedDeposits().forEach(deposit -> {
            System.out.printf("Processing FD with Principal %.2f linked to Owner %s %s...%n", 
                deposit.getPrincipal(), // Using getOverdraftLimit() or principal equivalent from source if named similarly
                deposit.calculateMaturityAmount() > 0 ? "Verified" : "Failed",
                "");
            deposit.creditMaturityAmount();
        });

        // 7. Output Final Status Visualizations via Aggregator Registry
        System.out.println("\n====== FINAL RECONCILIATION SUMMARY REPORT ======");
        
        System.out.println("\n=== All Registered Accounts ===");
        regionalBank.displayAccounts();

        System.out.println("\n=== All Active Fixed Deposits ===");
        regionalBank.displayDeposits();

        // Operation D: Remove an account cleanly and verify bank state structural updates
        System.out.println("\n[Action] Offboarding and removing Current Account Number: " + currentAccNum);
        boolean removed = regionalBank.removeAccount(currentAccNum);
        System.out.println("Removal Execution Successful Status: " + removed);

        System.out.println("\n=== Final Bank Aggregate State Structure ===");
        System.out.println(regionalBank);
    }
}

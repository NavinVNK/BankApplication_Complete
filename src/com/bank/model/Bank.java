package com.bank.model;

import java.util.ArrayList; import java.util.Collections; import java.util.List; import java.util.Optional;

import com.bank.exception.AccountException;
import com.bank.exception.BankException;
import com.bank.exception.DepositException;
/**
* ===========================================================
* Class Name :  Bank
* ===========================================================
*
* Aggregate Root of the Banking System.
*
* OO Relationship
*
* Bank ◇────── Account
*
* Bank ◇────── FixedDeposit
*
* Aggregation
*
* Bank manages Accounts and Fixed Deposits.
*
* SOLID
*
* SRP
* OCP
*
* ===========================================================
*/
public class Bank {

/*
Instance Variables
*/
/**
* Bank Name
*/
private final String name;

/**
* Branch Code
 
*/
private final String branchCode;

/**
* Aggregation
*
* Bank HAS-A collection of Accounts.
*/
private final List<Account> accounts;

/**
* Aggregation
*
* Bank HAS-A collection of Fixed Deposits.
*/
private final List<FixedDeposit> fixedDeposits;

/*
Constructor
*/

public Bank(String name, String branchCode) {

if (name == null || name.isBlank()) throw new BankException(
"Bank name cannot be empty.");
if (branchCode == null || branchCode.isBlank()) throw new BankException(
"Branch code cannot be empty.");
this.name = name;
this.branchCode = branchCode;
this.accounts = new ArrayList<>();

this.fixedDeposits = new ArrayList<>();
}

/*
Account Operations
*/

/**
* Adds a new account.
*/
public void addAccount(Account account) {

if (account == null)
throw new AccountException( "Account cannot be null.");
accounts.add(account);
}
 
/**
* Remove an account.
*/
public boolean removeAccount(long accountNumber) {
return accounts.removeIf(
account -> account.getAccountNumber()
== accountNumber);
}

/**
* Search Account.
*/
public Optional<Account> findAccount(long accountNumber) {
return accounts.stream()

.filter(account -> account.getAccountNumber()
== accountNumber)

.findFirst();
}

/**
* Returns all accounts.
*/
public List<Account> getAccounts() {
return Collections.unmodifiableList(accounts);
}
/*
Fixed Deposit Operations
*/

public void addFixedDeposit( FixedDeposit deposit) {
if (deposit == null)
throw new DepositException( "Deposit cannot be null.");
fixedDeposits.add(deposit);
}
public List<FixedDeposit> getFixedDeposits() {
return Collections.unmodifiableList(
 
fixedDeposits);
}
/*
Display Methods
*/

public void displayAccounts() {
accounts.forEach(System.out::println);
}
public void displayDeposits() {
fixedDeposits.forEach(System.out::println);
}
/*
Getters
*/
public String getName() {
return name;
}
public String getBranchCode() {

return branchCode;
}

@Override
public String toString() {

return """
Bank

Name	 : %s Branch	: %s Accounts : %d Deposits : %d """
.formatted(
name, branchCode, accounts.size(),
fixedDeposits.size());
}

}


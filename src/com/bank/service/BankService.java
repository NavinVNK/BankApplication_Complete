package com.bank.service;
import java.util.Optional;

import com.bank.factory.AccountCreationRequest;
import com.bank.factory.AccountFactory;
import com.bank.model.Account;
import com.bank.model.Bank;
import com.bank.model.FixedDeposit;

/**
* =============================================================
* Class Name : BankService
* =============================================================
*
* Service Layer
*
* Responsibilities
*
* • Coordinates business operations.
* • Uses AccountFactory.
* • Uses Bank.
* • Performs validation.
*
* Demonstrates
*
* • Layered Architecture
* • Dependency Injection
* • Factory Pattern
* • Optional
* • Exception Handling
 
*
* =============================================================
*/
public class BankService {

/**
* Dependency Injection
*/
private final Bank bank;
/**
* Constructor Injection
*/
public BankService(Bank bank) {
if (bank == null)
throw new IllegalArgumentException( "Bank cannot be null.");

this.bank = bank;
}
/*
Account Operations
*/

/**
* Opens a new account.
*/
public Account openAccount( AccountCreationRequest request) {

Account account =
AccountFactory.createAccount(request); bank.addAccount(account);
return account;
}

/**
* Deposit money.
*/
public void deposit(
long accountNumber,
double amount) {

Account account =
findExistingAccount(accountNumber);
account.credit(amount);
}

/**
* Withdraw money.
 
*/
public void withdraw(
long accountNumber,
double amount) {

Account account =
findExistingAccount(accountNumber);
account.debit(amount);
}

/**
* Close Account
*/
public boolean closeAccount(
long accountNumber) {

return bank.removeAccount(accountNumber);
}
/**
* Search Account
*/
public Optional<Account> searchAccount(long accountNumber) {

return bank.findAccount(accountNumber);
}
/**
* Transfer money.
*/
public void transfer(
long fromAccount, long toAccount, double amount) {
Account sender =
findExistingAccount(fromAccount);
Account receiver =
findExistingAccount(toAccount); sender.debit(amount);
receiver.credit(amount);
}
/*
Fixed Deposit
*/
public FixedDeposit createFixedDeposit(
 
long accountNumber, double principal, int years,
double rate) {

Account account =
findExistingAccount(accountNumber);

FixedDeposit fd =
new FixedDeposit(
account, principal, years, rate);
bank.addFixedDeposit(fd);

return fd;
}
/*
Utility Method
*/

/**
* Finds an account or throws an exception.
*/
private Account findExistingAccount(
long accountNumber) {

return bank.findAccount(accountNumber)

.orElseThrow(

() ->

new IllegalArgumentException( "Account "
+ accountNumber
+ " not found."));
}

}

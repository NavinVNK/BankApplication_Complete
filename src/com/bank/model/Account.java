package com.bank.model;
import java.util.ArrayList; import java.util.Collections; import java.util.List;

import com.bank.enums.AccountStatus;
import com.bank.enums.AccountType;
import com.bank.exception.CustomerException;
import com.bank.exception.InsufficientBalanceException;
import com.bank.exception.InvalidAmountException;

/**
* ============================================================
* Abstract Class :  Account
* ============================================================
*
* Represents the common behavior of every bank account.
*
* OOAD Relationship
*
*
* Account ◇──────── Person
*
* Aggregation
*
* SOLID
*
*
* SRP
* OCP
* LSP
*
* ============================================================
*/
public abstract class Account {

/*
Static Members
*/

/**
* Used to generate unique account numbers.
* (Later this responsibility can be moved to BankService.)
*/
private static long nextAccountNumber = 100001;
 
/*
Instance Variables
*/

/** Unique Account Number */ private final long accountNumber;

/** Account Holder */ private final Person owner;

/** Current Balance */ private double balance;

/** Account Type */
private final AccountType accountType;

/** Account Status */ private AccountStatus status;

/** Number of Transactions */ protected int transactionCount;

/** Transaction History */
private final List<Transaction> transactions;
/*
Constructor
*/

protected Account(Person owner,
double openingBalance, AccountType accountType) {
if (owner == null)
throw new CustomerException("Owner cannot be null");
if (openingBalance < 0)
throw new InvalidAmountException( openingBalance);

this.accountNumber = nextAccountNumber++;

this.owner = owner;

this.balance = openingBalance;
 
this.accountType = accountType;

this.status = AccountStatus.ACTIVE;

this.transactions = new ArrayList<>();
}

/*
Business Methods
*/

public void credit(double amount) { validateAmount(amount);
balance += amount; transactionCount++;
// Later
// addTransaction(...)
}
public void debit(double amount) { validateAmount(amount);
if (balance < amount) {
throw new InsufficientBalanceException( balance,amount);
//	throw new IllegalArgumentException("InsufficientBalance" + balance);	
}
balance -= amount;

transactionCount++;
}

protected void validateAmount(double amount) {

if (amount <= 0) {
throw new InvalidAmountException(amount);
	//throw new IllegalArgumentException("InvalidAmount" + amount);	
	
}
}
 
/**
* Implemented differently
* by Savings and Current accounts.
*/
public abstract double calculateInterest();

/*
Getters
*/

public long getAccountNumber() { return accountNumber;
}

public Person getOwner() { return owner;
}

public double getBalance() { return balance;
}
public AccountType getAccountType() { return accountType;
}

public AccountStatus getStatus() { return status;
}

public int getTransactionCount() { return transactionCount;
}

public List<Transaction> getTransactions() {

return Collections.unmodifiableList(transactions);
}

/*
Protected Methods
*/

protected void setBalance(double balance) {
 
this.balance = balance;
}

protected void setStatus(AccountStatus status) {

this.status = status;
}

protected void addTransaction(Transaction transaction) {

transactions.add(transaction);
}

/*
Object Methods
*/

@Override
public String toString() {

return """
Account Number : %d Owner	: %s %s
Balance	: %.2f
Type	: %s
Status	: %s Transactions : %d """
.formatted(
accountNumber, owner.getFirstName(), owner.getLastName(), balance,
accountType, status, transactionCount);
}
}


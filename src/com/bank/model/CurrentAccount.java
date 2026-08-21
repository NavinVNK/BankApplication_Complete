package com.bank.model;
import com.bank.enums.AccountType;
import com.bank.exception.InvalidAmountException;
import com.bank.exception.OverdraftLimitExceededException;

/**
* ============================================================
* Class Name :  CurrentAccount
* ============================================================
*
* Represents a Current Bank Account.
*
* OOAD Relationship
*
* CurrentAccount IS-A Account
*
* Demonstrates
*
* • Inheritance
* • Method Overriding
* • Runtime Polymorphism
* • Constructor Chaining
* • Business Rule Implementation
*
* Business Rule
*
* Current accounts support overdraft.
* No interest is paid.
*
* SOLID
*
* Open Closed Principle
* Liskov Substitution Principle
* ============================================================
*/
public class CurrentAccount extends Account {

/*
Constants
*/
/**
* Default overdraft limit.
*/
public static final double DEFAULT_OVERDRAFT_LIMIT = 5000.0;
 
/*
Instance Variable
*/

/**
* Maximum overdraft allowed.
*/
private double overdraftLimit;

/*
Constructor
*/

public CurrentAccount(Person owner,
double openingBalance) {

this(owner, openingBalance,
DEFAULT_OVERDRAFT_LIMIT);
}

/**
* Constructor with custom overdraft.
*/
public CurrentAccount(Person owner,
double openingBalance,
double overdraftLimit) {
super(owner, openingBalance,
AccountType.CURRENT);

if (overdraftLimit < 0) {
throw new InvalidAmountException( overdraftLimit);
}

this.overdraftLimit = overdraftLimit;
}

/*
Business Methods
*/

/**
* Available balance including overdraft.
 
*/
public double getAvailableBalance() {

return getBalance() + overdraftLimit;
}

/**
* Withdraw money.
*
* Allows overdraft.
*/ @Override
public void debit(double amount) { validateAmount(amount);
if (amount > getAvailableBalance()) {

throw new OverdraftLimitExceededException( );
}
/*
* Parent class checks only the balance.
* Since CurrentAccount has different rules,
* we update the balance directly.
*/
setBalance(getBalance() - amount);
transactionCount++;
}

/**
* Current accounts do not earn interest.
*/ @Override
public double calculateInterest() {

return 0.0;
}

/**
* Getter
*/
public double getOverdraftLimit() {
 
return overdraftLimit;
}

/**
* Setter
*/
public void setOverdraftLimit(double overdraftLimit) {

if (overdraftLimit < 0) {
throw new InvalidAmountException( overdraftLimit);
}

this.overdraftLimit = overdraftLimit;
}

@Override
public String toString() {

return super.toString()

+ """
Overdraft Limit : %.2f Available Amount : %.2f """
.formatted(
overdraftLimit, getAvailableBalance());
}
}


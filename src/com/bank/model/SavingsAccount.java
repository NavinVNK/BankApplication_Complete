package com.bank.model;
import com.bank.enums.AccountType;

/**
* ============================================================
* Class Name : SavingsAccount
* ============================================================
*
* Represents a Savings Bank Account.
*
* Relationship
*
* SavingsAccount IS-A Account
*
* Demonstrates:
* - Inheritance
* - Method Overriding
* - Runtime Polymorphism
* - Constructor Chaining
*
* SOLID
*
* OCP
* LSP
*
* ============================================================
*/

public class SavingsAccount extends Account {

/*
Constants
*/

/**
* Minimum balance that must always remain
* in the account.
*/
public static final double MINIMUM_BALANCE = 500.0;
/**
* Annual interest rate.
*/
public static final double INTEREST_RATE = 5.0;
 
/*
Constructor
*/

/**
* Creates a Savings Account.
*
* @param owner Customer
* @param openingBalance Initial Deposit
*/
public SavingsAccount(Person owner,
double openingBalance) {

super(owner, openingBalance, AccountType.SAVINGS);

if (openingBalance < MINIMUM_BALANCE) {

throw new IllegalArgumentException(

"Opening balance must be at least "
+ MINIMUM_BALANCE);
}
}
/*
Business Methods
*/
/**
* Withdraws money.
*
* Savings Account cannot go below
* the minimum balance.
*/ @Override
public void debit(double amount) { validateAmount(amount);
double remainingBalance = getBalance() - amount;

if (remainingBalance < MINIMUM_BALANCE) {
 
throw new IllegalArgumentException(

"Withdrawal denied. "
+ "Minimum balance "
+ MINIMUM_BALANCE
+ " must be maintained.");
}

/*
* Reuse the parent implementation.
*/

super.debit(amount);
}

/**
* Calculates yearly interest.
*/ @Override
public double calculateInterest() {

return getBalance() *
INTEREST_RATE / 100;
}
/**
* Credits yearly interest
* into the account.
*/
public void creditYearlyInterest() {

double interest = calculateInterest();
credit(interest);
}
@Override
public String toString() {

return super.toString()

+ """

Minimum Balance : %.2f
 
Interest Rate : %.2f %% """
.formatted(
MINIMUM_BALANCE, INTEREST_RATE);
}

}


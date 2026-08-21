package com.bank.model;
import java.time.LocalDate;
import java.util.Objects;

import com.bank.exception.DepositException;

/**
* =============================================================
* Class Name :  FixedDeposit
* =============================================================
*
* Represents a Fixed Deposit.
*
* OOAD Relationship
*
* Account	FixedDeposit
*
* Association
*
* The FixedDeposit collaborates with an Account,
* but neither owns the other.
*
* SOLID
*
* SRP
* OCP
*
 
* =============================================================
*/
public class FixedDeposit {

/*
Static Members
*/

/**
* Used to generate unique deposit numbers.
*/
private static long nextDepositNumber = 500001;

/*
Instance Variables
*/

/** Deposit Number */
private final long depositNumber;

/** Linked Bank Account */
private final Account linkedAccount;
/** Deposit Amount */ private final double principal;
/** Annual Interest Rate */ private final double interestRate;

/** Deposit Period */
private final int tenureInYears;

/** Deposit Date */
private final LocalDate startDate;
/** Maturity Date */
private final LocalDate maturityDate;
/*
Constructor
*/

public FixedDeposit(Account linkedAccount,
double principal,
int tenureInYears,
double interestRate) {
 
this.depositNumber = nextDepositNumber++;

this.linkedAccount = Objects.requireNonNull(linkedAccount,
"Linked account cannot be null.");

if (principal <= 0)
throw new DepositException( "Principal amount must be positive.");

if (interestRate <= 0)
throw new DepositException( "Interest rate must be positive.");

if (tenureInYears <= 0)
throw new DepositException( "Tenure must be positive.");

this.principal = principal; this.interestRate = interestRate; this.tenureInYears = tenureInYears;

this.startDate = LocalDate.now();
this.maturityDate = startDate.plusYears(tenureInYears);
}

/*
Business Methods
*/
/**
* Simple Interest
*/
public double calculateInterest() {
return principal * interestRate * tenureInYears / 100;
}

/**
* Maturity Amount
 
*/
public double calculateMaturityAmount() {

return principal + calculateInterest();
}

/**
* Credit maturity amount to linked account.
*/
public void creditMaturityAmount() {

linkedAccount.credit( calculateMaturityAmount());
}

/*
Getters
*/

public long getDepositNumber() {
return depositNumber;
}
public Account getLinkedAccount() {

return linkedAccount;
}

public double getPrincipal() {

return principal;
}
public double getInterestRate() {
return interestRate;
}
public int getTenureInYears() {

return tenureInYears;
}

public LocalDate getStartDate() {
 
return startDate;
}

public LocalDate getMaturityDate() {

return maturityDate;
}

@Override
public String toString() {

return """
Fixed Deposit

Deposit No		: %d Principal	 : %.2f Interest Rate : %.2f %% Tenure	: %d Years
Start Date		: %s Maturity Date : %s Interest	: %.2f Maturity Amount : %.2f """
.formatted(
depositNumber, principal, interestRate, tenureInYears, startDate, maturityDate, calculateInterest(),
calculateMaturityAmount());
}

}


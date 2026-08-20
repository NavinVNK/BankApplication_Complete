package com.bank.model;
import java.time.LocalDateTime;

import com.bank.enums.TransactionType;

/**
* ===========================================================
* Class : Transaction
* ===========================================================
*
* Represents a banking transaction.
*
* Relationship
*
* Account	Transaction
*
* Association
*
* ===========================================================
*/

public class Transaction {

/*
Static Variable
*/

private static long nextTransactionId = 1;

/*
Instance Variables
*/

private final long transactionId;

private final LocalDateTime transactionDate;

private final double amount;
private final TransactionType transactionType;
private final String description;
/*
 
Constructor
*/

public Transaction(double amount,
TransactionType transactionType, String description) {

this.transactionId = nextTransactionId++; this.transactionDate = LocalDateTime.now(); this.amount = amount;
this.transactionType = transactionType;

this.description = description;
}

/*
Getters
*/
public long getTransactionId() {
return transactionId;
}
public LocalDateTime getTransactionDate() {
return transactionDate;
}
public double getAmount() {
return amount;
}

public TransactionType getTransactionType() {

return transactionType;
}

public String getDescription() {

return description;
}
 
@Override
public String toString() {

return """
Transaction Id : %d Date	: %s Amount		: %.2f
Type	: %s Description		: %s """
.formatted(
transactionId, transactionDate, amount, transactionType, description);
}

}


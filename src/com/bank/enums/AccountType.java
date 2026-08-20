package com.bank.enums;
/**
* ===========================================================
* Enum : AccountType
* ===========================================================
*
* Represents all supported account types.
*
* Why Enum?
*
* Prevents invalid account type values.
*
* Example:
*
* AccountType.SAVINGS
*
* instead of
*
* "Savings"
*
* ===========================================================
*/

public enum AccountType {

/** Savings Account */ SAVINGS,

/** Current Account */ CURRENT,

/** Fixed Deposit */ FIXED_DEPOSIT,

/** Loan Account (Future) */LOAN

}


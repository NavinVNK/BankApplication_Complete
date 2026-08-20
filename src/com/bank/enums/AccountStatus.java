package com.bank.enums;
/**
* ===========================================================
* Enum : AccountStatus
* ===========================================================
*
* Represents the current state of an account.
*
* ===========================================================
*/

public enum AccountStatus {

/** Normal operating account */ ACTIVE,

/** Debit/Credit temporarily disabled */ BLOCKED,

/** Regulatory hold */ FROZEN,

/** Permanently closed */CLOSED

}


package com.bank.factory;

import com.bank.enums.AccountType;
import com.bank.exception.AccountException;
import com.bank.model.Account;
import com.bank.model.CurrentAccount; 
import com.bank.model.SavingsAccount;

/**
* ============================================================
* Class Name : AccountFactory
* ============================================================
*
* Factory Pattern
*
* Responsible ONLY for creating Account objects.
*
* Benefits
*
* - Centralized object creation
* - Loose coupling
* - Open for extension
* - Easy testing
*
* ============================================================
*/
public final class AccountFactory {

/**
* Private constructor.
*
* Utility class.
*/
private AccountFactory() {
}

/**
* Factory Method
*/
public static Account createAccount( AccountCreationRequest request) {

if (request == null) {
throw new AccountException( "Request cannot be null.");
}

return switch (request.accountType()) {
 
case SAVINGS ->

new SavingsAccount(
request.owner(), request.openingBalance());

case CURRENT ->

new CurrentAccount(
request.owner(), request.openingBalance(), request.overdraftLimit());

default ->

throw new UnsupportedOperationException( "Unsupported account type : "
+ request.accountType());
};
}
}


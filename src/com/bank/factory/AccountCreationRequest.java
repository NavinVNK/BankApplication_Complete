package com.bank.factory;
import com.bank.enums.AccountType;
import com.bank.model.Person;
/**
* Request object for creating an account.
*
* Java 16+ Record:
* Immutable, concise, automatically provides
* constructor, getters, equals(), hashCode(),
* and toString().
*/
public record AccountCreationRequest( Person owner,
double openingBalance, AccountType accountType, double overdraftLimit
) {
}


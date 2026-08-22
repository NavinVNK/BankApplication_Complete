package com.bank.ui;

import java.util.Scanner;

import com.bank.enums.AccountType;
import com.bank.factory.AccountCreationRequest;
import com.bank.model.Account; import com.bank.model.Address; import com.bank.model.Person; import com.bank.service.BankService;

/**
* ===========================================================
* Class Name : Menu
* ===========================================================
*
* Presentation Layer
*
* Responsibilities
*
* • Display Menu
* • Read User Input
* • Call BankService
* • Display Results
*
* Menu NEVER contains business logic.
*
* ===========================================================
*/
public class Menu {

/*
Instance Variables
*/

private final Scanner scanner;

private final BankService service;

/*
Constructor
*/
public Menu(BankService service) {
 
this.service = service;

this.scanner = new Scanner(System.in);
}

/*
Main Menu
*/

public void start() {

int choice;

do {

displayMenu();

choice = readInteger("Enter Choice : ");

try {

switch (choice) {
case 1 -> openAccount();
case 2 -> deposit();

case 3 -> withdraw();

case 4 -> searchAccount();

case 5 -> transfer();
case 6 -> createFixedDeposit();
case 0 ->
System.out.println( "\nThank You");
default ->
System.out.println( "Invalid Choice");

}

}
 
catch (Exception ex) { System.out.println(
"\nERROR : "

+ ex.getMessage());
}

} while (choice != 0);

scanner.close();
}

/*
Display Menu
*/

private void displayMenu() { System.out.println("""
=================================== BANK MANAGEMENT SYSTEM
===================================
1.	Open Account
2.	Deposit
3.	Withdraw
4.	Search Account
5.	Transfer

6.	Fixed Deposit

0.	Exit

=================================== """);
}
 
/*
Open Account
*/

private void openAccount() { System.out.println("\nCustomer Details"); System.out.print("Customer Id : ");
int id = scanner.nextInt(); scanner.nextLine(); System.out.print("First Name : "); String first = scanner.nextLine(); System.out.print("Last Name : "); String last = scanner.nextLine(); System.out.print("Age : ");
int age = scanner.nextInt(); scanner.nextLine(); System.out.print("Phone : "); String phone = scanner.nextLine(); System.out.print("Email : "); String email = scanner.nextLine(); System.out.println("\nAddress"); System.out.print("Door No : "); int door = scanner.nextInt(); scanner.nextLine(); System.out.print("Street : ");
 
String street = scanner.nextLine(); System.out.print("City : ");
String city = scanner.nextLine(); System.out.print("State : "); String state = scanner.nextLine(); System.out.print("PIN : ");
int pin = scanner.nextInt(); System.out.print("Opening Balance : "); double balance = scanner.nextDouble(); System.out.println("""
1.	Savings
2.	Current """);
int type = scanner.nextInt(); AccountType accountType =
type == 1 ?

AccountType.SAVINGS
:
AccountType.CURRENT;
double overdraft = 0;
if (accountType == AccountType.CURRENT) { System.out.print(
"Overdraft Limit : ");
 
overdraft = scanner.nextDouble();
}

Address address =

new Address( door, street, city, state, pin);
Person person =

new Person( id, first, last, age, phone, email,
address); AccountCreationRequest request =
new AccountCreationRequest( person,
balance, accountType, overdraft);
 
Account account = service.openAccount(request);
System.out.println("""

Account Created Successfully """);

System.out.println(account);

}

/*
Deposit
*/

private void deposit() {

long accountNo = readLong("Account Number : ");
double amount = readDouble("Amount : ");
service.deposit(accountNo, amount); System.out.println(
"Amount Deposited.");
}
/*
Withdraw
*/

private void withdraw() {

long accountNo = readLong("Account Number : ");
 
double amount = readDouble("Amount : ");
service.withdraw(accountNo, amount); System.out.println(
"Withdrawal Successful.");
}

/*
Search
*/

private void searchAccount() {

long accountNo = readLong("Account Number : ");
service.searchAccount(accountNo)
.ifPresentOrElse( System.out::println,
() -> System.out.println( "Account Not Found"));
}
/*
Transfer
*/
private void transfer() {
long from =

readLong("From Account : ");

long to =

readLong("To Account : ");
 
double amount = readDouble("Amount : ");
service.transfer( from,
to, amount);
System.out.println(

"Transfer Successful.");
}

/*
Fixed Deposit
*/

private void createFixedDeposit() {
long account =
readLong("Account Number : ");

double principal = readDouble("Principal : ");
int years =
readInteger("Years : ");
double rate =
readDouble("Interest Rate : "); System.out.println(
service.createFixedDeposit( account,
 
principal, years, rate));
}

/*
Utility Methods
*/

private int readInteger(String message) { System.out.print(message);
return scanner.nextInt();
}

private long readLong(String message) { System.out.print(message);
return scanner.nextLong();
}
private double readDouble(String message) { System.out.print(message);
return scanner.nextDouble();
}
}


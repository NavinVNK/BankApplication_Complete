package com.bank.app;
import com.bank.model.Bank;
import com.bank.service.BankService; import com.bank.ui.Menu;
/**
* ============================================================
* Class Name : BankApplication
* ============================================================
*
* Entry Point of the Banking Management System.
*
* Responsibilities
*
* 1. Create domain objects.
* 2. Wire dependencies.
* 3. Start Presentation Layer.
*
* OOAD Concept
*
* Composition Root
*
* Layer
*
* Application Layer
*
* Java Version
*
* Java 21
*
* ============================================================
*/
public final class BankApplication {
 
/**
* Private constructor.
*
* Prevents object creation because
* this class contains only the entry point.
*/
private BankApplication() {
}

/**
* Application Entry Point.
*
* JVM starts execution here.
*
* @param args Command line arguments
*/
public static void main(String[] args) { System.out.println("""
===================================== BANK MANAGEMENT SYSTEM
=====================================
Java Master Course Demonstration
===================================== """);
/*
* Step 1
* Create Domain Object
*/
Bank bank =
new Bank(
"State Bank of India", "SBI001");
/*
* Step 2
* Dependency Injection
*/
BankService service =
new BankService(bank);

/*
* Step 3
* Presentation Layer
 
*/
Menu menu =
new Menu(service);

/*
* Step 4
* Start Application
*/ menu.start();

/*
* Program Ends Here
*/ System.out.println("""

===================================== APPLICATION CLOSED
===================================== """);
}

}

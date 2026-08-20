package com.bank.model;

import java.util.Objects;

/**
* ============================================================
* Class Name : Person
* ============================================================
*
* Represents a bank customer.
*
* OOAD Relationship
*
* Person ♦──────── Address
*
* Composition
*
* Every Person owns exactly one Address.
*
* SOLID Principle
*
* Single Responsibility Principle (SRP)
*
* The Person class stores and manages only
* customer related information.
*
* ============================================================
*/

public class Person {

/*=========================================================
Instance Variables
=========================================================*/

/** Unique Customer Number */ private final int customerId;

/** First Name */ private String firstName;
/** Last Name */ private String lastName;
/** Customer Age */
 
private int age;

/** Mobile Number */ private String phone;

/** Email Address */ private String email;

/**
* Composition
*
* Address belongs to Person.
*/
private Address address;

/*=========================================================
Constructor
=========================================================*/

/**
* Constructor Injection
*
* Person cannot exist without Address.
*/
public Person(int customerId, String firstName, String lastName,
int age, String phone, String email,
Address address) {
this.customerId = customerId; this.firstName = firstName; this.lastName = lastName;
setAge(age);
this.phone = phone;
this.email = email;

this.address = Objects.requireNonNull(address, "Address cannot be null");
}

/*=========================================================
 
Business Methods
=========================================================*/

/**
* Updates customer address.
*/
public void updateAddress(Address newAddress) {

this.address = Objects.requireNonNull(newAddress, "Address cannot be null");
}

/**
* Validates Age
*/
public void setAge(int age) {

if (age < 18) {

throw new IllegalArgumentException( "Customer must be at least 18 years old.");
}
this.age = age;
}
/**
* Displays customer details.
*/
public void displayPerson() {

System.out.println(this);
}
/*=========================================================
Getter Methods
=========================================================*/
public int getCustomerId() {
return customerId;
}

public String getFirstName() {

return firstName;
 
}

public String getLastName() {

return lastName;
}

public int getAge() {

return age;
}

public String getPhone() {

return phone;
}

public String getEmail() {

return email;
}
public Address getAddress() {
return address;
}
/*=========================================================
Setter Methods
=========================================================*/
public void setFirstName(String firstName) {
this.firstName = firstName;
}

public void setLastName(String lastName) {

this.lastName = lastName;
}

public void setPhone(String phone) {

this.phone = phone;
}
 
public void setEmail(String email) {

this.email = email;
}

/*=========================================================
Object Methods
=========================================================*/

@Override
public String toString() {

return "Person{" +
"customerId=" + customerId +
", firstName='" + firstName + '\'' + ", lastName='" + lastName + '\'' + ", age=" + age +
", phone='" + phone + '\'' +
", email='" + email + '\'' + ", address=" + address + '}';
}
@Override
public boolean equals(Object obj) {
if (this == obj) return true;

if (!(obj instanceof Person other)) return false;

return customerId == other.customerId;
}
@Override
public int hashCode() {
return Integer.hashCode(customerId);
}
}


package com.bank.model;
/**
*
* Class Name : Address
*
* Responsibility:
* Represents the postal address of a customer.
*
* OOAD Relationship:
* This class participates in COMPOSITION with Person.
*
* Person ♦──────── Address
*
* A Person owns exactly one Address.
* If Person is destroyed, Address is also destroyed.
*
* SOLID Principle:
* SRP (Single Responsibility Principle)
* Address only stores address information.
*
* Author : Java Master Course
* Java Version : Java 21
*
*/
public class Address {

/*=========================================================
Instance Variables
=========================================================*/

/** House / Door Number */ private int doorNo;

/** Street Name */ private String street;

/** City Name */ private String city;
/** State Name */ private String state;
/** Postal Code */ private int postalCode;
 
/*=========================================================
Constructors
=========================================================*/

/**
* Parameterized Constructor
*
* Constructor Injection ensures that an Address object
* is always created with complete information.
*/
public Address(int doorNo,
String street, String city, String state,
int postalCode) {

this.doorNo = doorNo; this.street = street; this.city = city; this.state = state;
this.postalCode = postalCode;
}
/*=========================================================
Getter Methods
=========================================================*/
public int getDoorNo() { return doorNo;
}
public String getStreet() { return street;
}

public String getCity() { return city;
}

public String getState() { return state;
}

public int getPostalCode() { return postalCode;
 
}

/*=========================================================
Setter Methods
=========================================================*/

public void setDoorNo(int doorNo) { this.doorNo = doorNo;
}

public void setStreet(String street) { this.street = street;
}

public void setCity(String city) { this.city = city;
}

public void setState(String state) { this.state = state;
}
public void setPostalCode(int postalCode) { this.postalCode = postalCode;
}
/*=========================================================
Utility Methods
=========================================================*/

@Override
public String toString() {
return doorNo + ", "
+ street + ", "
+ city + ", "
+ state + " - "
+ postalCode;
}
}

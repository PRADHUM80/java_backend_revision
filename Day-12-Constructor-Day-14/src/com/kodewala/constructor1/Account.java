package com.kodewala.constructor1;

public class Account {
	
	int amount;
	String name; // Person1 -> 200, Person -> 3000.
	
//	if developer is not providing any constructor in a class then compiler 
//	Constructor (no arguments Constructor)....
	
	Account()
	{
		System.out.println("Inside Account");
	}
	
	Account(int amount, String name)
	{
		System.out.println("Inside Account (int amount, String name)");
		this.amount = amount;
		this.name = name;
	}

}

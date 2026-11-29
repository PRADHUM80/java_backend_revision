package com.revisied.oops.Revision1;

public class Pay 
{
//	Creating a Encapsulation....
	
	private int balance;

//	creating a Constructor...
	public Pay(int balance) 
	{
		super();
		this.balance = balance;
	}

//	create a setterMethod or Methods..

	public void doDebit(int amount)
	{
		balance = balance - amount;
	}
	
//	create a setterMethod or Methods..
	
	public void doCredit(int amount)
	{
		balance = balance - amount;
	}
	
//	getMethod Or getters Methods.
	
	public int getBalance()
	{
		return balance;
	}
		
}

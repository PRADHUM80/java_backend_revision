package com.revisied.oops.Encapsulation0;

public class Pay 
{
//	create a Encapsulation..
	private int balance;

	public Pay(int balance) 
	{
		super();
		this.balance = balance;
	}

	
//	Setter...
//	Method doDebit
	public void doDebit(int amount)
	{
//		Modify Data...
		balance = balance - amount;
	}
//	Method doCredit..
	public void doCredit(int amount)
	{
		balance = balance + amount;
	}
	
	
//	Getters
	
	public int getBalance()
	{
		return balance;
	}
	

}

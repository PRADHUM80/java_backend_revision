package com.revisied.oops.Encapsulation0;

public class Payment 
{
//	public int balance; // public is not used bcz any one can modify the data so im using  Private..
	
	private int balance;
	

	public Payment(int balance) 
	{
		super();
		this.balance = balance;
	}
	
	
	public void doCredit(int amount)
	{
		if(amount > 0)
		{
//		    Modifying The Data
			balance = balance + amount;
		}
	}
	
	
	public void doDebit(int amount)
	{
//		Modifying The Data.
		balance = balance - amount;
	}
	
//  Using Getters Methods Bcz Data is Private so u can Access The Balance..
//	getters
	
	public int getBalance()
	{
		return balance;
	}
}

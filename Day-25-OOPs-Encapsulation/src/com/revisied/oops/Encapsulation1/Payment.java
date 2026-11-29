package com.revisied.oops.Encapsulation1;

public class Payment 
{
//*****imp..	public int balance; // any one modify the balance OR Without ur Permission modifying....so using Private.......
	private int balance; // Data Or Variable..

	public Payment(int balance) 
	{
		super();
		this.balance = balance;
	}
	
	
//	Setter Methods
	public void doDebit(int amount)
	{
//		Modifying The Data..
		balance = balance - amount;
	}

//	Setter Methods
	public void doCredit(int amount)
	{
		if(amount > 0)
		{
//			modifying the data.
			balance = balance + amount;
		}
	}
	
//	Getter Methods
	public int getAmount()
	{
		return balance;
	}
	
	
	
}

package com.revisied.oops.Encapsulation1;

public class FundTransfer 
{
	private String accountHolderName;
	private String accountNumber;
	private int balance;
//	private int amount;
	
	public FundTransfer(String accountHolderName, String accountNumber, int balance) 
	{
		super();
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
//		this.amount = amount;
	}
	
//	Setter..
	public void doCredit(int amount)
	{
		if(amount > 0)
		{
			balance = balance + amount;
		}
	}
	
//	setter..
	public void doDebit(int amount)
	{
		balance = balance - amount;
	}

	
//	getter..
	public int getFund()
	{
		return balance;
	}

	
}

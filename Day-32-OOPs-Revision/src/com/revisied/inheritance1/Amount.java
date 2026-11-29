package com.revisied.inheritance1;

public class Amount 
{
	public void doTransaction(int amount)
	{
		System.out.println("Transaction Successful..");
	}
}

class SavingAccount extends Amount
{
	@Override
	public void doTransaction(int amount)
	{
		System.out.println("SavingAccount Transaction Successful..");
	}
	
}

class CurrentAccount extends Amount
{
	@Override
	public void doTransaction(int amount)
	{
		System.out.println(" CurrentAccount Transaction Successful..");
	}
}

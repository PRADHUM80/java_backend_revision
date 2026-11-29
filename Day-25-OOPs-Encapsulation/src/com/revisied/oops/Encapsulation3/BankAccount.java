package com.revisied.oops.Encapsulation3;

public class BankAccount 
{
	private double balance = 5000;
	
	public void setWithdraw(int amount)
	{
		if(amount < balance)
		{
			balance = balance - amount;
			System.out.println("Withdraw Successfuly !!!." + balance);
		}
		else
		{
			System.out.println("Insufficent Balance..");
		}
	}
	
	public double getBalance()
	{
		return balance;
	}
}

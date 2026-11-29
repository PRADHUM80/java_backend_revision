package com.revisied.encapsulation1;

public class BankAccount 
{
	private String accNumber;
	private String accHolderName;
	private double balance;
	
	public BankAccount(String accNumber, String accHolderName, double balance) 
	{
		super();
		this.accNumber = accNumber;
		this.accHolderName = accHolderName;
		this.balance = balance;
	}
	
	public void doTransfer(double amount)
	{
		if(amount > 0)
		{
			System.out.println("amount is Positive..");
			balance = balance - amount;
			System.out.println("Transaction succes");
		}
		else if(amount > balance)
		{
			System.out.println("Insufficent Balance..");
		}
		else
		{
		
			System.out.println(" ");
			
		}
	}
	
	
	public double getBalance()
	{
		return balance;
	}
	
}

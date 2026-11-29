package com.revisied.Inheritance4;



class BankAccount
{
	String accountHolder;
	double balance;
	
	public BankAccount(String accountHolder, double balance) 
	{
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	
	double calculateInterest()
	{
		return balance * 1 / 100.0;
	}
	
	
}

class SavingAccount extends BankAccount
{

	public SavingAccount(String accountHolder, double balance) 
	{
		super(accountHolder, balance);
	}
	
	@Override
	double calculateInterest()
	{
		return balance * 5 / 100;
	}
	
	
	
}

class CurrentAccount extends BankAccount
{

	public CurrentAccount(String accountHolder, double balance) 
	{
		super(accountHolder, balance);
		
	}
	
	@Override
	double calculateInterest()
	{
		return balance  * .5 / 100;
	}
	
}



public class Bank {

	public static void main(String[] args) 
	{
		
		SavingAccount s1 = new SavingAccount("Pradhum", 38765.00);
		
		
		CurrentAccount c1 = new CurrentAccount("Sahwaj", 29000.00);
		
		System.out.println("Account Holder : " + s1.accountHolder);
		System.out.println("Saving Interest: " + s1.calculateInterest());
		
		System.out.println();
		
		System.out.println("Account Holder  : " + c1.accountHolder);
		System.out.println("Current Interest  : " + c1.calculateInterest());
		

	}

}

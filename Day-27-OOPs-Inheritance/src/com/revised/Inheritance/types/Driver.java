package com.revised.Inheritance.types;

// Parent Class..
class Account
{
	public void accountBalance(double balance)
	{
		System.out.println("Balance is : " + balance);
	}
}

// Single Inheritace..
class SavingAccount extends Account
{
	public void accountBalance(double balance)
	{
		System.out.println("Balance is : " + balance);
	}
	
}

// Mutlilevel Inheritance..
class CurrentAccount extends SavingAccount
{
	public void accountBalance(double balance)
	{
		System.out.println("Balance is : " + balance);
	}
	
}

// hierarchial Inheritance...
class Pension extends Account
{
	public void accountBalance(double balance)
	{
		System.out.println("Balance is : " + balance);
	}
}



public class Driver {

	public static void main(String[] args) 
	{
//		Single Inheritance..
		
		System.out.println("Single Inheritance...");
		SavingAccount sacc = new SavingAccount();
		sacc.accountBalance(2000.00);
		
//		MultiLevel Inheritance.
		System.out.println("Mutlilevel Inheritance...");
		CurrentAccount cacc = new CurrentAccount();
		cacc.accountBalance(2000.00);
		
		
//		Hierarchical Inheritance.
		System.out.println("Hierarchical Inheretance....");
		Pension pacc = new Pension();
		pacc.accountBalance(3000.00);
	}

}

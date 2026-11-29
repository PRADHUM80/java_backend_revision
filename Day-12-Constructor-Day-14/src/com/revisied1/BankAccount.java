package com.revisied1;

public class BankAccount 
{
	private final String accountNumber;
	private String customerName;
	private double balance;
	
//	Creating a Constructor  --> Parametrized Constructor..

	public BankAccount(String accountNumber, String customerName, double balance) 
	{
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.balance = balance;
		
		System.out.println("Bank Account Created SuccessFully!.");
	}
	
	
//	Deposit Money
	public void deposit(double amount)
	{
//		if amount is greater than 0.
		if(amount > 0)
		{
			balance = balance + amount;
			System.out.println("Amount Deposited. " + amount);
		}
		else
		{
			System.out.println("Invailed Deposit Amount");
		}
	}
	
	
//	Withdraw Money
	public void withdraw(double amount)
	{
//		Withdraw amount cannot be zero and Less Than Balance or Equal.
		if(amount > 0 && amount <= balance)
		{
			balance -= amount;
			System.out.println("Withdraw amount : " + amount);
		}
		else
		{
			System.out.println("Insufficent Balance !!! ");
		}
	}
	
//	Show Details..
	public void displayDetails()
	{
		System.out.println("Account Number : " + accountNumber);
		System.out.println("Customer Name : " + customerName);
		System.out.println("Balance : " + balance);
	}
}

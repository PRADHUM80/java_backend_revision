package com.kodewala.constructor.this5;

public class BankAccount 
{
	void deposit()
	{
		System.out.println("Amount Deposited..");
	}
	
	void checkBalance()
	{
		System.out.println("Balanced Checked..");
	}
	
	void displayAccount()
	{
		this.deposit();
		this.checkBalance();
	}

}

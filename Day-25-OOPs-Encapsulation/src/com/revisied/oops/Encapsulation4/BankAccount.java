package com.revisied.oops.Encapsulation4;

public class BankAccount 
{

//	private 
	String accHolderName;
	String accNumber;
	double balance = 10000;
	
//	Initialize the Constructor..
	public BankAccount(String accHolderName, String accNumber) 
	{
		super();
		this.accHolderName = accHolderName;
		this.accNumber = accNumber;
//		this.balance = balance;
	}
	
//	Setter
	public void setTransfer(double amount)
	{
		if(amount > 0 && balance > amount)
		{
			balance = balance - amount;
			System.out.println("Remaining Balance : " + balance);
		}
		else
		{
			System.out.println("insufficent Balance");
		}
	}
	
//	Getter
	
	public double getTransfer()
	{
		return balance;
	}

	
}

package com.revisied.oops.Encapsulation0;

public class FundTransfer 
{
	private String accountHolderName;
	private String accountNumber;
	private int balance;
	
	public FundTransfer(String accountHolderName, String accountNumber, int balance) 
	{
		super();
		this.accountHolderName = accountHolderName;
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	public String getAccountHolderName() 
	{
		return accountHolderName;
	}
	public void setAccountHolderName(String accountHolderName) 
	{
		this.accountHolderName = accountHolderName;
	}
	public String getAccountNumber() 
	{
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) 
	{
		this.accountNumber = accountNumber;
	}
	public int getBalance() 
	{
		return balance;
	}
	public void setBalance(int balance) 
	{
		this.balance = balance;
	}
	
	public void transferFund(int amount)
	{

        if (amount <= 0) 
        {
            System.out.println("Amount must be positive.");
        }
        else if (amount > balance)
        {
            System.out.println("Insufficient balance.");
        }
        else 
        {
            balance = balance - amount;
            System.out.println("Transfer successful!");
            System.out.println("Transferred Amount: " + amount);
        }
	}
}

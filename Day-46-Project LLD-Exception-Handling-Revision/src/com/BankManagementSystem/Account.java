package com.BankManagementSystem;

public class Account 
{
	private final String accountNumber;
	private String customerName;
	private double balance;
	private boolean active;
	
	public Account(String accountNumber, String customerName, double balance, boolean active) 
	{
		super();
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.balance = balance;
		this.active = active;
	}
	
	public String getAccountNumber()
	{
		return accountNumber;
	}
	
	public double getBalance()
	{
		return balance;
	}
	
	public boolean isActive()
	{
		return active;
	}
	
	public String getCustomerName() {
	    return customerName;
	}
		
	public void deductBalance(double amount)
	{
		balance -= amount;
	}
	
}

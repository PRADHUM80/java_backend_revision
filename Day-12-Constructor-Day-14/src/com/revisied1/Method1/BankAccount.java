package com.revisied1.Method1;

public class BankAccount 
{
/**
 * Methods --> A method is a block of code that performs a particular task.
 * 
 * Why Do Use Methods ..?
 * 1. Reuse The Code.
 * 2. Keep Code Clean.
 * 3. Mark code Easy to UnderStand.
 * 4. Make Debugging is Easier.
 * 5. Divide a large Program into Small pcies..
 * 
 * 
 * Syntax --> 
 * AccessModifier static/NonStatic Return Type MethodsName(PArameter)
 * {
 * }
 * public static int add(int a, int b).....
 */
	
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
	
	
//	Deposit Methods 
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
	
	
//	Withdraw Methods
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
	
    // 3. Check Balance Method
    public double checkBalance() 
    {
        return balance;
    }
    
    // 4. Display Details Method
    public void displayDetails()
    {
    		System.out.println("Account Number: " + accountNumber);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Balance: " + balance);
    }
    
    
//    5. Transfer Money.
    public void transferMoney(BankAccount reciver, double amount)
    {
    		if(amount > 0 && amount <= balance)
    		{
    			this.balance = balance - amount;
    			reciver.balance = balance + amount;
    			System.out.println("Money TransferSucessFully!!");
    		}
    		else
    		{
    			System.out.println("Transaction Failed...");
    		}
    }
}

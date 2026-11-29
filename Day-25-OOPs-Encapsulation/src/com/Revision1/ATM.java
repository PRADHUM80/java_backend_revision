package com.Revision1;
/**
 * Encapsulation --> Waraping Data(VAriable) & Methods into a Single Uint And Protecting Data From Direct Access
 * Setters --> Set The Value
 * Getters --> Get The Value
 * 
 * Why Do Use Encapsulation ..?
 * . Data Protection
 * . Validation
 * . Control Access
 * . Maintainable
 * 
 * 
 */
//Create a BankAccount class.
public class ATM 
{
//	Declare accountNumber, accountHolderName, and balance as private.
	private int pin;
	private double balance;
	private String accountHolder;
	
//	Constructor..
//	Create getter methods.
	public ATM(int pin, double balance, String accountHolder) 
	{
		this.pin = pin;
		this.balance = balance;
		this.accountHolder = accountHolder;
	}
	
//	Check Pin.
	public boolean checkPin(int enterdPin)
	{
		return this.pin == enterdPin;
	}
	
//	Withdraw Money
//	Do not allow negative deposits or withdrawals.
//	Do not allow withdrawal if the balance is insufficient.
	public void withdrawMoney(int enterdPin, double amount)
	{
		if(!checkPin(enterdPin))
		{
			System.out.println("Invalid PIN");
		}
		else if(amount <= 0)
		{
			System.out.println("Invailed Amount");
		}
		else if(amount > balance)
		{
			System.out.println("Insufficent Balance");
		}
		else
		{
			balance -= amount;
			System.out.println("Withdraw Successful.. !!! " + balance);
		}
	}
	
	// Check Balance
    public void checkBalance(int enteredPin) 
    {

        if (checkPin(enteredPin)) 
        {
            System.out.println("Account Holder: " + accountHolder);
            System.out.println("Available Balance: " + balance);
        }
        else 
        {
            System.out.println("Invalid PIN");
        }
    }
	
	
}

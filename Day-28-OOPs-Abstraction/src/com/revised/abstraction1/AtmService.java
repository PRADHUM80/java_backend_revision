package com.revised.abstraction1;

public class AtmService 
{
//	Public --> functionality Exposed OutSide The Class..
	public void withdrawCash(int pin, double amount)
	{
		verifyPin(pin);
		checkSufficientBalance(amount);
		deductAccountBalance(amount);
		remainingBalance(amount);
		printRecipt();
		
	}
	
//	Core Functionality :- Using Private..for Data Hiding..
	private boolean verifyPin(int pin)
	{
		System.out.println("ATM Service. verifyPin()....");
		return true;
	}
	
//	Core Functionality..
	private boolean checkSufficientBalance(double amount)
	{
		System.out.println("ATM Service.ccheckSufficientBalance()...");
		return true;
	}
	
//	Core Functionality..
	private boolean deductAccountBalance(double amount)
	{
		System.out.println("ATM Service.deductAccountBalance()....");
		return true;
	}

//	Core Functionality..
	public void remainingBalance(double amount)
	{
		System.out.println("ATM Service .remainingBalance()...");
	}
	
//	Core Functionality...
	private void printRecipt()
	{
		System.out.println("ATM Service. printRecipt().....");
	}
	

}

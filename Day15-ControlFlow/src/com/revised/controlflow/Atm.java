package com.revised.controlflow;

public class Atm 
{
	public int withdraw(int balance, int amount)
	{
		if(balance <= 0)
		{
			System.out.println("Invailed Amount");
		}
		else if(amount > balance)
		{
			System.out.println("Insufficent Balance..");
		}
		else if(amount % 100 != 0 )
		{
			System.out.println("Enetr amount  in multiples of 100.");
		}
		else
		{
			balance = balance - amount;
			
			System.out.println("Withdrawal Successful..");
			System.out.println("Remaining Balance = " + balance);
		}
		return balance;
	}
}

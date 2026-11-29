package com.revised.polymorphism4;

public class CrediCardPayment extends Payment
{
	@Override
	public void doPayment()
	{
		System.out.println("CreditCardPayment is Successfully!!..");
	}
	
	public void cashBack()
	{
		System.out.println("CashBack : 5000");
	}
}

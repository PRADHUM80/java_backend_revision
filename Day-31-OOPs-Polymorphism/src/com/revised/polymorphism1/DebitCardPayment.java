package com.revised.polymorphism1;

public class DebitCardPayment extends Payment
{
	@Override
	public void doPayment()
	{
		System.out.println("DebitCardPayment . doPayment()...");
	}
}

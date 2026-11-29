package com.revised.polymorphism1;

public class UPIPayment extends Payment
{
	@Override
	public void doPayment()
	{
		System.out.println("UPIPayment. doPayment()...");
	}
}

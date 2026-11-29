package com.revised.polymorphism4;

public class NetBankingPayment extends Payment
{
	@Override
	public void doPayment()
	{
		System.out.println("NetBAnking Payment is Successfully.!!!");
	}
}

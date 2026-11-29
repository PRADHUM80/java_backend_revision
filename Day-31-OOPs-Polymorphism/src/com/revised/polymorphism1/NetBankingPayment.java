package com.revised.polymorphism1;

public class NetBankingPayment extends Payment
{
	@Override
	public void doPayment()
	{
		System.out.println("NetBankingPayment.  doPayment()..");
	}
}

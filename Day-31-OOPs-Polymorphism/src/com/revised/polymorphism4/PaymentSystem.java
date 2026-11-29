package com.revised.polymorphism4;

public class PaymentSystem {

	public static void main(String[] args) 
	{
		
		PaymentProcess paymentProcess = new PaymentProcess();
		
//		user#1
		NetBankingPayment netBank = new NetBankingPayment();
		paymentProcess.processPayment(netBank);
		
//		user#2
		DebitCard db = new DebitCard();
		paymentProcess.processPayment(db);
		
//		user#3
		CrediCardPayment credit = new CrediCardPayment();
		paymentProcess.processPayment(credit);
		
		
//		user#4
		UPIPayment upi = new UPIPayment();
		paymentProcess.processPayment(upi);

	}

}

package com.revised.polymorphism1;

public class PaymentSystem {

	public static void main(String[] args) 
	{
		PaymentProcess paymentProcess = new PaymentProcess();
		
//		 for the user#1, he/she selected payment method as a Credit Card
		CreditCardPayment card = new CreditCardPayment();
		
		paymentProcess.processPayment(card);
		
//		for the user#2, he/she selected payment method as a NetBanking..
		NetBankingPayment netPayment = new NetBankingPayment();
		
		paymentProcess.processPayment(netPayment);
		
//		for the user#3, he/she selected payment method as a DebitCard..
		DebitCardPayment dbPayment = new DebitCardPayment();
		paymentProcess.processPayment(dbPayment);
		
//      for the user#4, he/she selected payment method as a UPIPayment
		UPIPayment upi = new UPIPayment();
		paymentProcess.processPayment(upi);
		
		

	}

}

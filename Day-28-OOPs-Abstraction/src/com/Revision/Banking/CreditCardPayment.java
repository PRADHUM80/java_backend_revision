package com.Revision.Banking;

public class CreditCardPayment extends Payment
{
	 private String cardNumber;

	 public CreditCardPayment(String customerName, double amount, String cardNumber) 
	 {
		super(customerName, amount);
		this.cardNumber = cardNumber;
	 }

	 @Override
	 public void pay() {
		// TODO Auto-generated method stub
		 	System.out.println("Payment Through Credit Card");
	        System.out.println("Card Number: " + cardNumber);
	        System.out.println("Payment Successful!");
		
	 }

	 
}

package com.revisied.Inheritance5;

//Concepts: Runtime polymorphism, inheritance, method overriding, upcasting.
//Parent class
class Payment
{
//	Methods For Override..
	void processPayment(double amount) 
	{
		System.out.println("Processing Payment........");
	}


}

 // Ectends Keywords .. 
class UPIPayment extends Payment
{
	@Override
	void processPayment(double amount)
	{
		double finalAmount =  amount - (amount * 2 / 100);
		System.out.println("UPI Payment : " +  finalAmount);
	}
}

class CardPayment extends Payment
{
	@Override
	void processPayment(double amount)
	{
		double finalAmount = amount - (amount * 3 / 100);
		System.out.println("Card PAyment : " + finalAmount);
	}
	
}

class CashPayment extends Payment
{
	@Override
	void processPayment(double amount)
	{
		System.out.println("Cash Payment : " + amount);
	}
}


public class PaymentProcessing {

	public static void main(String[] args) {
		
//		Here Calling PArent class Reference to Child  class
		Payment p;
		p = new  UPIPayment();
		p.processPayment(1000);
		
		p = new CardPayment();
		p.processPayment(1000);
		
		p = new CashPayment();
		p.processPayment(1000);

	}

}

package com.Revision.Banking;

public class UpiPayment extends Payment
{
	private String upiId;

	public UpiPayment(String customerName, double amount, String upiId)
	{
		super(customerName, amount);
		this.upiId = upiId;
	}
	
	    @Override
	    public void pay()
	 	{ 
	        System.out.println("Payment Through UPI");
	        System.out.println("UPI ID: " + upiId);
	        System.out.println("Payment Successful!");
	    }
}

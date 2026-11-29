package com.kodewala.constructor2;

class Invoice extends Object
{
	static int gst = 18;
	
	int amount;
	String itemName;
	String billingAddress;
	String customerId;
	String customerName;
	
	
    Invoice(int amount, String itemName, String billingAddress, String customerId, String customerName)

    {
	
		this.amount = amount;
		this.itemName = itemName;
		this.billingAddress = billingAddress;
		this.customerId = customerId;
		this.customerName = customerName;
	}
	
	
}

public class Main {

	public static void main(String[] args) {
		
		Invoice inv = new Invoice(18000, "i Phone18", "BTM 2nd Satage Bangalore", "C4321", "Pradhum");
		
		Invoice inv1 = new Invoice(5000, "oppo", "BTM 2nd Satage Bangalore", "C0987", "Shawaj");
		
		System.out.println("first Invoice : " + inv.amount + ", " + inv.customerId + ", " + inv.gst);
		
		System.out.println("Second Invoice : " + inv1.amount + ", " + inv1.customerId + ", " + inv1.gst);
		
		
		
		

	}

}

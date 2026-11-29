package com.revised.polymorphism1;

public class Main {

	public static void main(String[] args) 
	{
		
		DeliveryProcess deliveryprocess = new DeliveryProcess();
		deliveryprocess.processDelivery(new Ekart());
		deliveryprocess.processDelivery(new ExpressBee());
		
//		add a new Delivery partner...after 2years..
		deliveryprocess.processDelivery(new Zepto());
		
		/**
		 * S --> Single Responsibility..
		 * O --> Open & Close Principle-cannot modify previous code.. (OCP)..
		 * L
		 * I
		 * D
		 */
		
		
		
//		without Solid Principle..
		Delivery del = new Delivery();
		deliveryprocess.processDelivery(del);
		
		
	
	}

}

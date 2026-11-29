package com.revisied.oops.Encapsulation1;

public class Driver {

	public static void main(String[] args) 
	{
		
		Payment pay = new Payment(1000);
		
		pay.doCredit(200);
		/*
		 * pay.doCredit(200000); 
		 * pay.balance = 200000; anyone can change this .....
		 * 
		 * so using the Private Data 
		 */
		
		pay.doDebit(500);
//		
		System.out.println(pay.getAmount());
		
	
		

	}

}

package com.revisied.oops.Encapsulation0;

public class Driver {

	public static void main(String[] args) 
	{
		
		Payment pay = new Payment(1000);
		
		pay.doCredit(200);
		
//		System.out.println(pay.balance); // 1200 Public can access but Private cannot access ...
		
//		SomeOne Modify This PAyment
//		pay.balance = 2000000;
//		System.out.println(pay.balance);
		/*
		 * This wrong way.
		 * its not ProPer Encapsulation class
		 * so i am using Data Private and Methods Public 
		 * Methods Are Setters && Getters.
		 * then i use Payment Class Data is Private And Get The Value is Getter Methods.
		 */
		
		System.out.println(pay.getBalance()); //1200
		
		pay.doDebit(300);
		
		System.out.println(pay.getBalance()); //900 
	}

}

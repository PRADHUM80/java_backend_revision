package com.revisied.oops.Revision1;

public class PayMain {

	public static void main(String[] args) 
	{
		
		Pay p = new Pay(2000);
		
		p.doDebit(500);
		System.out.println(p.getBalance()); // 1500
		
		p.doCredit(1000);
		System.out.println(p.getBalance()); // 2500

	}

}

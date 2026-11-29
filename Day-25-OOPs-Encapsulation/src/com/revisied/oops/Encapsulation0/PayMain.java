package com.revisied.oops.Encapsulation0;

public class PayMain {

	public static void main(String[] args) 
	{
		Pay p = new Pay(2000); // main balance 2000.
		
		p.doDebit(500);
		System.out.println(p.getBalance());
		
		p.doCredit(1000);
		System.out.println(p.getBalance());

	}

}

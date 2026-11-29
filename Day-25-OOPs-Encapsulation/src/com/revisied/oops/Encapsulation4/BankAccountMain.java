package com.revisied.oops.Encapsulation4;

public class BankAccountMain {

	public static void main(String[] args) 
	{
		
		BankAccount acc = new BankAccount("Pradhum", "SBI000987654");
		
		acc.setTransfer(2500);
		
		System.out.println(acc.getTransfer());

	}

}

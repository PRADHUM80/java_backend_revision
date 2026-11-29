package com.revisied.encapsulation1;

public class BankAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAccount acc = new BankAccount("SBI09876", "Pradhum", 5000);
		
		acc.getBalance();
		
		System.out.println(acc.getBalance());
		
		acc.doTransfer(2000);
		System.out.println(acc.getBalance());
		

	}

}

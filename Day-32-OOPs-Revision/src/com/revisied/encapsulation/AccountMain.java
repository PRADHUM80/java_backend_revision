package com.revisied.encapsulation;

public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Account acc = new Account("SBI", 3330);
		
		acc.credit(70);
		
		System.out.println(acc.getBalance());

	}

}

package com.revised.override1;



public class AccountMain {

	public static void main(String[] args) 
	{
		
		SavingAccount s = new SavingAccount();
		s.openAccount("Pradhum", 5000);
		
		Account acc = new Account();
		acc.openAccount("Ankit", 44440);

	}

}

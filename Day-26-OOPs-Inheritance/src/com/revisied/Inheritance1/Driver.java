package com.revisied.Inheritance1;

public class Driver {

	public static void main(String[] args) 
	{
	
//		object callling child class...
		SavingAccount acc = new SavingAccount();
		
		acc.openBankAccount("Pradhum", "BTM", "Saving");
		
		acc.openBankAccount("Shawaj", "Bomanhali", "current");
		
		acc.openSavingAccount("Aakash", "Jharkhand", "Saving");
		
		

	}

}

package com.revisied1;

public class BankMain {

	public static void main(String[] args) 
	{
		BankAccount acc = new BankAccount("345678987654", "Pradhum Kumar", 9000.0);
		acc.displayDetails();
		System.out.println("----------------");
        acc.deposit(2000);
        acc.withdraw(1000);
        acc.displayDetails();
        System.out.println("================");
        
//        Customer -2
        BankAccount acc1 = new BankAccount("23456734", "Sahwaj-Ansari", 5000.0);
        acc1.displayDetails();
		System.out.println("----------------");
		acc1.deposit(8000);
		acc1.withdraw(3000);
		acc1.displayDetails();
		
		
//		Output
/**
 * Bank Account Created SuccessFully!.
Account Number : 345678987654
Customer Name : Pradhum Kumar
Balance : 9000.0
----------------
Amount Deposited. 2000.0
Withdraw amount : 1000.0
Account Number : 345678987654
Customer Name : Pradhum Kumar
Balance : 10000.0
================
Bank Account Created SuccessFully!.
Account Number : 23456734
Customer Name : Sahwaj-Ansari
Balance : 5000.0
----------------
Amount Deposited. 8000.0
Withdraw amount : 3000.0
Account Number : 23456734
Customer Name : Sahwaj-Ansari
Balance : 10000.0

 */
        
	}

}

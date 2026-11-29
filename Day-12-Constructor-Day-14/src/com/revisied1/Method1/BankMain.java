package com.revisied1.Method1;

public class BankMain {

	public static void main(String[] args) 
	{
		BankAccount acc1 = new BankAccount("123456798", "Pradhum", 5000.0);
		
		// Display Account Details
        acc1.displayDetails();
        System.out.println("----------------");
        // Deposit
        acc1.deposit(2000);
        // Withdraw
        acc1.withdraw(1000);
        // Check Balance
        System.out.println("Current Balance: " + acc1.checkBalance());
      
        
        System.out.println("-----------------");

        
        BankAccount acc2 = new BankAccount("987654321", "Ankit Kumar", 8000.0);
        acc2.displayDetails();
        System.out.println("-----------------");
        acc2.deposit(2000);
        acc2.withdraw(5000);
        
//        TransferMoney
        
        acc1.transferMoney(acc2, 1000.0);
        System.out.println("Sender Deatils!!");
        acc1.displayDetails();
        System.out.println("-----------------");
        System.out.println("Reciver Deatils!!");
        acc2.displayDetails();
        
        
	}

}

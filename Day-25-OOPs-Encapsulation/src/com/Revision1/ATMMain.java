
package com.Revision1;

public class ATMMain {

	public static void main(String[] args) 
	{
		ATM atm = new ATM(1269, 5000.0, "Pradhum");
		
		System.out.println("Welcome to HDFC ATM.");
		
		int enterdPin = 1269;
		
		if(atm.checkPin(enterdPin))
		{
			System.out.println("PIN Verified SuccessFully!!");
			
			atm.withdrawMoney(enterdPin, 2000.0);
			
			atm.checkBalance(enterdPin);
		}
		else
		{
			System.out.println("Invailed Pin..");
		}

	}

}

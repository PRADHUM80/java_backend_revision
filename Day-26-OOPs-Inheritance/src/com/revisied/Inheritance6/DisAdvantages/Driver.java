package com.revisied.Inheritance6.DisAdvantages;
/*
 * DisAdvantages...
 * 1. Tightly Cupled.
 * 2. heavy Loading .
 * 3. Code Complexity. 
 * 4. is-a --> Tightly Coupled.
 * 5. Has - a  --> Loosly coupled.
 * 
 * 
 * 
 */


class Account
{
	
	public void openAccount(String userId, String email) // x --> x + 1.
	{
		System.out.println("Account. openAccount()");
	}
}


class SavingAccount extends Account
{
	@Override // Changing the super class methods functionalities.
	public void openAccount(String userId, String email)
	{
		System.out.println("SavingAccount. openAccount()");
	}
}

class SrCitAccount extends SavingAccount
{
	@Override
	public void openAccount(String userId, String email)
	{
		System.out.println("SrCitAccount.openAccount()");
	}
}

class PensionAccount extends SrCitAccount
{
	@Override
	public void openAccount(String userId, String email)
	{
		System.out.println("PensionAccount.openAccount");
	}
}


public class Driver {

	public static void main(String[] args) 
	{
		

		PensionAccount pacc = new PensionAccount();
		pacc.openAccount("pradhum123", "pradhum@123");
	}

}

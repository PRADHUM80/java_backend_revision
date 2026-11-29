package com.revisied.Inheritance1;

// SavingAccount --> is-a ---> Account..
//extends the account class.. ya parent class
public class SavingAccount  extends Account
{

//	open saving account and get using existing clas..
	public void openSavingAccount(String name, String address, String type)
	{
		
//		reusing the existing Code...
		openBankAccount(name, address, type);
	}
}

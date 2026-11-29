package com.revised.override1;

 class Account 
{
	int minBalance = 10000;
	
	public String openAccount(String name, int balance)
	{
		// some 100 Line Code ---> x
		System.out.println("Account. openAccount()....");
		return "some String";
	}
}	
	class SavingAccount extends Account
	{
//		Rules ...
		/*
		 * 1. Method Name Should Be Same..
		 * 2. Type Order And Number Args Should Be Same..
		 * 3. ReturnType Should Be Same --> Except Covarient.
		 * 4. AccessModifiers --> Should be Same Or Widen( public --> Public,
		 * 	  protected --> protected, public .) ..or Not reduced..
		 * 5. Exception.
		 * 6. Private Methods Cannot be Override.
		 * 
		 */
		
		@Override // You are telling compiler that i am overriding methods , pls Check all Rules..
		public String openAccount(String _name, int _balance)
		{
//			200 Line of Code .. x+1;
			System.out.println("Account.SavingAccount()...");
			return "Some String";
		}
	}




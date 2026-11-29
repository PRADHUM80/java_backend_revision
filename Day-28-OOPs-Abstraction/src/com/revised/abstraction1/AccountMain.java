package com.revised.abstraction1;

public class AccountMain {

	public static void main(String[] args) 
	{
		Account acc = new Account();
		
		// The caller only knows about openAccount(), not the internal steps....
		acc.openAccount("Pradhum", "Bhubaneswar", "MZBPK5388R");
		

	}

}

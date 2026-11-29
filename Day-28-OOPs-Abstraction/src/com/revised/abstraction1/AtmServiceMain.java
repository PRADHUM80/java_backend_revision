package com.revised.abstraction1;

public class AtmServiceMain {

	public static void main(String[] args) 
	{
		AtmService atm = new AtmService();
		
//      The caller only knows about openAccount(), not the internal steps....
		
		atm.withdrawCash(4567, 40000);

	}

}

package com.revisied.abstraction;

public class AccountMain {

	/**
	 * @author 
	 * 
	 * @param args
	 */
	public static void main(String[] args) 
	{

//		Account acc = new Account("Pradhum", 876);
		
		Account acc = new Account();
		
//		Here Calling only Public Methods. Not in PrivateMethods..
		acc.doSomeThing();

	}

}

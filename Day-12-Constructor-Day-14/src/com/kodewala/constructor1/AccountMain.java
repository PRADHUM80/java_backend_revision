package com.kodewala.constructor1;

public class AccountMain 
{
	
	public static void main(String[] args) {
		
//		Type Reference = new Class()..
		Account acc = new Account(); //Account ("Pradhum" , 2000) 
		
		System.out.println(acc.amount + " " + acc.name);
		
		Account acc1 = new Account(2000,"Pradhum"); //revrese order string and int giveing error..
		System.out.println(acc1.amount + " " + acc1.name);
		
	}

}

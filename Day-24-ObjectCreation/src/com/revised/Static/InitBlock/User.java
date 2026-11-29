package com.revised.Static.InitBlock;

public class User
{

	String userName;
	String userId;
	String mobileNumber;
	
/*OBJECTS:- Two Types..
 * 1. Static Init Blocks.
 * 2. Instance Init Blocks.
 * Static blocks will get executed just after the class Loading .  One Time Executed.
 * 	Objects are So many created but static blocks Executes Only One Time..
 */

	static
	{
		System.out.println("i am in Static init Blocks1...");
		
		System.out.println("i am in Static init Blocks2...");
		System.out.println("i am in Static init Blocks3...");
		

	}
	
public User(String userName, String userId, String mobileNumber) {
		super(); // Either Super And This key Word..  Super is Default.....
		
		System.out.println("User.User(String userName, String userId, String mobileNumber)... Constructor...");
		this.userName = userName;
		this.userId = userId;
		this.mobileNumber = mobileNumber;
	}	
	
}

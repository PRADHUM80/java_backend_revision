package com.kodewala.constructor3;

class SuperUser extends Object
{
	
}

public class User extends SuperUser
	{
		String userName;
		String userId;
		String mobile;
		User(String userName, String userId, String mobile) 
	{
		this(300); // callling the same class User Constructor....
		this.userName = userName;
		this.userId = userId;
		this.mobile = mobile;
	}
		public User(int number) 
		{
			System.out.println("No Arguments of This Object..");
		}
		
		
	
	

}

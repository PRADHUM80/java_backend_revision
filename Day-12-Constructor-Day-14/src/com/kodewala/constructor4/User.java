package com.kodewala.constructor4;

class SuperUser extends Object
{
	SuperUser(int a)
	{
		super();  // compiler take this type..Or call super class with no args constructor..
//		Executes remaining steps if any....
	}
}

public class User extends SuperUser
{
	String userName;
	String userId;
	String mobile;
	
	User(String userName, String userId, String mobile) {
		
		super(23); // if the FirstLine of Constructor is Either Super  OR This . if u r not writing Super or This.
		//then Complier will consider super()
		
		this.userName = userName;
		this.userId = userId;
		this.mobile = mobile;
	}
	
	
	
}

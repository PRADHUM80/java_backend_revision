package com.kodewala.constructor5;

public class User 
{
	String name;
	String type;
	String country;
	
	public User(String name, String type, String country) {
		
		this.name = name;
		this.type = type;
		this.country = country;
	}
	
	User()
	{
//		system is setting /, init default valuess..
		this("Pradhum123", "user_id", "IND"); // Calling User Class Constructor....
	}

	
	
	
	
}

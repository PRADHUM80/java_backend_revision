package com.revised.string;

class User
{
	String firstName;
	public User(String firstName) {
		super();
		this.firstName = firstName;
}
		
}

public class Main 
{

	public static void main(String[] args) 
	{
		String s1 = "Pradhum";
		String s2 = "Pradhum";
		
		System.out.println(s1 == s2);
		
		
		User user1 = new User("Pradhum");
		User user2 = new User("Pradhum");
		
		System.out.println(user1 == user2);
 // == compares references for objects, while new creates a new object every time.
	}

}

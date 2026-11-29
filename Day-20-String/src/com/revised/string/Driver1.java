package com.revised.string;




class User
{

	String firstName;

	public User(String firstName) {
		super();
		
		this.firstName = firstName;
	}

	
	
}
public class Driver1 {

	public static void main(String[] args) {
		
//		Literal string
		String city1 = "Bangalore"; // step : One Object Created  . Address --> abc123
		String city2 = "Bangalore";  // Existing Object and using Address--> abc123.....
		// Existing Object and using Address--> abc123.....
		String city3 = "Bangalore";
		// Existing Object and using Address--> abc123.....
		String city4 = "Bangalore";
		// Existing Object and using Address--> abc123.....
		String city5 = "Bangalore";
		
		System.out.println(city1 == city4);
		
		System.out.println(city1.equals(city2));  // case sensitive..
		
//		new Keyword 
		User user1 = new User("Pradhum");
		User user2 = new User("Pradhum");
		
		System.out.println(user1.equals(user2)); //false
//		user1.equals(user2) ka output false aa raha hai because User class ne equals() method ko override nahi kiya hai.
		
		
		

	}

}

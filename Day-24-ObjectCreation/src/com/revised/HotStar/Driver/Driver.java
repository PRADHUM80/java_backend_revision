package com.revised.HotStar.Driver;

import com.revised.HotStar.User;

public class Driver {

	public static void main(String[] args) 
	{
		
//		User usr1 = new User("Hot123", "Pradhum", "Free");
//		User usr2 = new User("Hot456", "Pradhum", "Free");
//		User usr3 = new User("Hot789", "Pradhum", "Free");
//		User usr4 = new User("Hot987", "Pradhum", "Free");
//		User usr5 = new User("Hot654", "Pradhum", "Free");
//		User usr6 = new User("Hot321", "Pradhum", "Free");
//		
//		
//		User usr7 = new User("Pradhum123", "Paid");
//		User usr8 = new User("Ankit456", "Paid");
//		
		
		
//		using Loop...
		for(int i =1; i <= 10000; i++)
		{
			User usr = new User("guest", "free");
		}
		System.out.println("Total live users are : " + User.liveUserCount);
	
		
	}

}

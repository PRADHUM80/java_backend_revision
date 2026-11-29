package com.revised.LiveTv.Main;

import com.revised.LiveTv.User;

public class Main {

	public static void main(String[] args) 
	{
		User u1 = new User("StarGold", "Paid");
		User u2 = new User("News18", "free");
		
		User u3 = new User("SoneyLiv", "Soney123", "Paid");
		User u4 = new User("StarSports", "Sports123", "free");
		
		for(int i = 1; i <= 1000; i++)
		{
			User u = new User("Guest", "free");
		}
		
		System.out.println("Total live People Watching TV : " + User.liveUserCount);
	}

}

package com.revised.controlflow;

public class TripPlanner 
{
	public String suggestPlan(String from, String to, int budget)
	{
		String suggestion = null;
		
		if(budget <= 1000)
		{
			suggestion = "You can be Home Only !!!!";
			System.out.println(suggestion);
		}
		else if(budget > 1000 && budget <= 3000)
		{
			suggestion = "You Can Visit With in City like LalBagh..";
			System.out.println(suggestion);
		}
		else if(budget > 3000 && budget <= 5000)
		{
			suggestion = "You can hire a taxi and visited near by place like Mysore ...";
			System.out.println(suggestion);
		}
		else
		{
			System.out.println("You Can Visited Goa.........");
		}
		return suggestion;
	}
}

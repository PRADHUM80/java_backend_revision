package com.revised.controlflow;

public class Travel 
{
	public String goTravel(String from, String to, int budget)
	{
		String plan = null;
		
		if(budget <= 1000)
		{
			plan = "You Travel Home Town!!!!";
			System.out.println(plan);
		}
		else if(budget > 1000 && budget <= 3000)
		{
			plan = "You can Visited Your Distic.......";
			System.out.println(plan);
		}
		else if(budget > 3000 && budget <= 5000)
		{
			plan = "You Can Travel Near By Beach...";
			System.out.println(plan);
		}
		
		else
		{
			plan = "You Visited AnyWhere in your Area..";
			System.out.println(plan);
		}
		return plan;
	}
}

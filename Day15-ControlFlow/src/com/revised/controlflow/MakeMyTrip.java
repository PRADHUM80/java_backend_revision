package com.revised.controlflow;

public class MakeMyTrip 
{
	String goDiscount(String from, String to, int fare)
	{
		String dis = null;
		
		if(fare <= 5000)
		{
			dis = "Discount is not Applied";
			System.out.println(dis);
		}
		else if(fare > 5000 && fare <= 10000)
		{
			dis = "Total discount is 10%";
			System.out.println(dis);
		}
		
		else if(fare > 10000 && fare <= 10000)
		{
			dis = "Total discount is 15%";
			System.out.println(dis);
		}
		else
		{
			dis = "maxm dis per person is 1250";
			System.out.println(dis);
		}
		
		return dis;
	}
}

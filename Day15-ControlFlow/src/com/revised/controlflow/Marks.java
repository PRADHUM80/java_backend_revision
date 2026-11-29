package com.revised.controlflow;

public class Marks 
{
	public double markPercentage(int c, int java, int py)
	{
		int percentage = 0;
		 
		 if(percentage >= 85)
		 {
			 System.out.println("Congarts .. you got 1st Division........ ");
		 }
		 
		 else if (percentage < 85 && percentage > 60)
		 {
			 System.out.println("you got 2nd Division..");
		 }
		 
		 else if(percentage < 60 && percentage >40)
		 {
			 System.out.println("you got 3rd Division..");
		 }
		 else
		 {
			 System.out.println("fail..");
		 }
		 
		 return percentage;
		 
		
	}
}

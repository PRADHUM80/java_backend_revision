package com.revised.switchcase;

public class Day {

	public static void main(String[] args) 
	{
		
		Day week = new Day();
		
		int days = Integer.parseInt(args[0]);
		
		week.identifyDay(days);
		
		
		

	}
	
	public void identifyDay(int num)
	{
		switch (num) {
		case 1:
			System.out.println("Mon");
			break;
			
		case 2:
			System.out.println("Tue");
			break;
			
		case 3:
			System.out.println("Wed");
			break;
			
		case 4:
			System.out.println("Thu");
			break;
			
		case 5:
			System.out.println("fri");
			break;
			
		case 6:
			System.out.println("Sat");
			break;
			
		case 7:
			System.out.println("Sun");
			break;

		default:
			System.out.println("invailed number");
			break;
		}
	}

}

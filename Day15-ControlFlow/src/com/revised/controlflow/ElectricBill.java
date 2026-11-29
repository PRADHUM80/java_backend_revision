package com.revised.controlflow;

public class ElectricBill 
{
	public int calculateBill(int units)
	{
		if(units <= 100)
		{
			System.out.println("Per Unit Rs 5.");
			int res = 5 * units;
			System.out.println(res);
		}
		else if(units > 100 && units <= 200)
		{
			System.out.println("Per Unit Rs 7.");
			int res = 7 * units;
			System.out.println(res);
		}
		
		else if(units > 200 && units <= 300)
		{
			System.out.println("Per Unit Rs 10.");
			int res = 10 * units;
			System.out.println(res);
		}
		
		else
		{
			System.out.println("Per unit  Rs 15.");
			int res = 15 * units;
			System.out.println(res);
		}
		return units;
	}
}

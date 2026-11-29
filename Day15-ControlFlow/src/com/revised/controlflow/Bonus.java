package com.revised.controlflow;

public class Bonus
{
	public void calculateBonous(int salary, int experience, String performance)
	{
		double bonus = 0;
		if(experience < 2)
		{
			bonus = 0;
		}
		else if(experience <=5)
		{
			if(performance.equals("Excellent"))
			{
				bonus = salary * 0.15;
			}
			else if(performance.equals("Good"))
			{
				bonus = salary * 0.18;
			}
			else
			{
				bonus = salary * 0.05;
			}
		}
		else
		{
			if(performance.equals("Excellent"))
			{
				bonus = salary * 0.20;
			}
			else if(performance.equals("Good"))
			{
				bonus = salary * 0.15;
			}
			else
			{
				bonus = salary * 0.10;
			}
		}
		
		double finalSalary  = salary + bonus;
		System.out.println("Salary : " + salary);
		System.out.println("Bonus : " + bonus);
		System.out.println("Final Salary : " + finalSalary);;
	}
}

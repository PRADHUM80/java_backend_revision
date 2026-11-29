package com.revisied.oops.Encapsulation4;

public class EmployeeBonus 
{
	private String name;
	private double salary;
	private double bonus = 0;
	
//	Initialize name and salary using a constructor.
	public EmployeeBonus(String name, double salary) 
	{
		this.name = name;
		this.salary = salary;
//		this.bonus = bonus;
	}
	
//	Create a calculateBonus() method that accepts a bonus amount.
	public void calculateBonus(double amount)
	{
		if(amount > 0)
		{
			bonus = bonus + amount;
			System.out.println("Bonus Added successfully !!.");
		}
		else
		{
			System.out.println("Invalid bonus amount!!");
		}
	}
	
	public double getSalary()
	{
		return salary;
	}
	
	public double getBonus()
	{
		return bonus;
	}
	
	
}

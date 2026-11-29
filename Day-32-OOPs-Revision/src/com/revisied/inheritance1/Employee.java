package com.revisied.inheritance1;

public class Employee
{
	 public double calculateSalary() 
	{
        return 30000;
    }
}

class Developer extends Employee 
{

    @Override
    public double calculateSalary() 
    {
        return 30000 + 5000; // Salary + bonus
    }
}
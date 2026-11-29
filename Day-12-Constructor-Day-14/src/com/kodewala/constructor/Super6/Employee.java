package com.kodewala.constructor.Super6;

public class Employee 
{
	Employee(int salary)
	{
		System.out.println("Salary is : " + salary);
	}
}

class Developer extends Employee
{
	Developer(int salary)
	{
		super(salary);
		System.out.println("Developer Constructor called..");
	}
}

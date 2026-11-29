package com.kodewala.constructor.this5;

public class Employee1 
{
	void showName()
	{
		System.out.println("Print ShowMethods..");
		System.out.println("Name :- " + "Pradum Kumar");
	}
	
	void showSalary()
	{
		int salary = 30000;
		System.out.println("Print showSalary Methods..");
		System.out.println("Salary :- " + salary);
	}
	
	void display()
	{
		System.out.println("Display Method is Start...");
		this.showName();
		this.showSalary();
		System.out.println("Display Method is End..");
	}

}

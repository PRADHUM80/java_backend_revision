package com.revisied.Inheritance3;

// Parent Class..
public class EmployeeSalary 
{
	
//	Attributes or Generics...
	String name;
	double basicSalary;
	
//	Constructor...
	public EmployeeSalary(String name, double basicSalary) 
	{
//		Current Object showing..
		this.name = name;
		this.basicSalary = basicSalary;
	}
	
//	Methods..
	public void calculateSalary()
	{
		System.out.println(name);
		System.out.println("Basic Salary : " + basicSalary);
	}
	
}

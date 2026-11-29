package com.revisied.Inheritance3;

/*
 * EmployeeManager --> Child Or  Sub Class.
 * EmployeeSalary --> PArent or Super Class.
 * 
 */
public class EmployeeManager extends EmployeeSalary 
{

//	Data 
	double bonus;

//	Constructor..
	public EmployeeManager(String name, double basicSalary, double bonus) 
	{
		super(name, basicSalary);
		this.bonus = bonus;
	}
	
	
	@Override
//	Method Override Parent Class To Child Class..
	public void calculateSalary()
	{
		System.out.println("Name : " + name);
		System.out.println("Basic Salary : " + basicSalary);
		System.out.println("Bonus : " + bonus);
		System.out.println("Total Salary is : " + (basicSalary + bonus));
	}
	
}

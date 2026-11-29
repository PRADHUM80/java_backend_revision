package com.kodewala.constructor.this5;

public class Employ 
{
	Employ()
	{
		this("Ankit" , 30000);
		System.out.println("Default Construcor..");
	}
	
	Employ(String name, int salary)
	{
		System.out.println("Employee Name : " + name);
		System.out.println("Employee salary : " + salary);
		System.out.println("Parameterized Constructor");
	}
	
	public static void main(String[] args) {
		Employ emp = new Employ();
	}
}

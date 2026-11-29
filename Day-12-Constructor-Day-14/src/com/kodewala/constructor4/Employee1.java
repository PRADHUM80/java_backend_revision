package com.kodewala.constructor4;

public class Employee1 
{
	Employee1()
	{
		this("Pradhum", 22);
		System.out.println("No Args............");
	}
	
	Employee1(String name, int age)
	{
		System.out.println("Name is : " + name);
		System.out.println("Age is : " + age);
	}
}

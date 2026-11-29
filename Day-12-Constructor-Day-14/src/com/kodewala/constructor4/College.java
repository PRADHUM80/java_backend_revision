package com.kodewala.constructor4;

public class College 
{
	String name;
	int age;
	
	College(String name, int age)
	{
		this.name = name;
		this.age = age;
		System.out.println("College...");
	}
}

class Manager extends College
{
	String department;

	public Manager(String name, int age, String department) {
		super(name, age);
		this.department = department;
		System.out.println("Manager.........");
	}
	
	void display()
	{
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Department : " + department);
		
	}
}



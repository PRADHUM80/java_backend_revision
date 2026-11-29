package com.kodewala.constructor4;

public class Student 
{
	Student()
	{
		System.out.println("Default Constructor..");
	}
	
	Student(String name)
	{
		this(); // Calls The Current Class Constructor...
		System.out.println("Name : " + name);
	}
}

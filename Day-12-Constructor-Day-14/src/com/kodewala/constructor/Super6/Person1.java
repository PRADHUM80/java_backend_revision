package com.kodewala.constructor.Super6;

public class Person1
{
	Person1(String name)
	{
		 System.out.println("Name is : " + name);
		
	}
}

class Student1 extends Person1
{

	Student1(String name) {
		super(name); 
		System.out.println("Student1 Printing..");
		
	}
	
}
package com.kodewala.constructor4;

public class Person 
{
	Person(String name ,int age)
	{
		System.out.println("Name is : " + name);
		System.out.println("Age : " + age);
	}
}

class Student1 extends Person
{
	Student1(String name, int age)
	{
		super(name , age);
		System.out.println("Student Printing...");
	}
}
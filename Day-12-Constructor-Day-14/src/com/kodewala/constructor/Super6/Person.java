package com.kodewala.constructor.Super6;

//Parent Class
public class Person
{
	void showDetails()
	{
		System.out.println("Person Deatils...");
	}
}

// Child Class
class Student extends Person
{
	void display()
	{
		super.showDetails();
		System.out.println("Student Deatils...");
	}
	
}

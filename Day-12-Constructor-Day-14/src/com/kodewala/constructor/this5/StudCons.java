package com.kodewala.constructor.this5;

public class StudCons {
	
//	Default Constructor...
	StudCons()
	{
		System.out.println("Default Constructor..");
	}
	
//	Parameterized Constructor...
	StudCons(String name)
	{
		this("Pradhum", 22); // Calls the current Constructor 
		System.out.println("Name : " + name);
	
	}
	
	StudCons(String name, int age)
	{
		System.out.println("para-3 start");
		System.out.println("Name is : " + name);
		System.out.println("Age is : " + age);
	}

	public static void main(String[] args) {
		
		StudCons obj = new StudCons("yes");

	}

}

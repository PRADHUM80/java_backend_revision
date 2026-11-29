package com.kodewala.constructor.this5;

public class Student2 
{
	Student2()
	{
		this("Pradhum" , 22);
			System.out.println("No arguments....");
	}
	
	Student2(String name, int age)
	{
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		
	}

	public static void main(String[] args) {
		Student2 std = new Student2();
	}


}

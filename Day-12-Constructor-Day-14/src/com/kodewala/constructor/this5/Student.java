package com.kodewala.constructor.this5;

public class Student {
	
	String name;
	int age;
	
	Student(String name, int age) 
	{
		this.name = name;
		this.age = age;
	}
	
	public static void main(String[] args)
	{
		Student s = new Student("Pradhum", 22);
		System.out.println(s.name);
		System.out.println(s.age);
		
	}
}

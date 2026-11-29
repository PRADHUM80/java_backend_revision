package com.kodewala.constructor.this5;

public class Student1 {
	
	void display()
	{
		System.out.println("Name : " + "Pradhum Kumar");
	}
	
	void showStudent()
	{
		this.display();
	}

	public static void main(String[] args) {
		
		Student1 s1 = new Student1();
		s1.display();
		s1.showStudent();

	}

}

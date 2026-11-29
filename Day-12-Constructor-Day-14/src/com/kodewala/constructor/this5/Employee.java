package com.kodewala.constructor.this5;

public class Employee 
{
	void display()
	{
		System.out.println("Employee Details..");
	}
	
	void show()
	{
		this.display();
	}
	
	public static void main(String[] args) 
	{
		Employee obj = new Employee();
		obj.show();
	}
}

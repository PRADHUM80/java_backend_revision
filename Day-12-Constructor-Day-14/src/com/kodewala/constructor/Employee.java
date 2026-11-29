package com.kodewala.constructor;

public class Employee {
	
	String name;
	int salary;
//	creating constructor..
	Employee(String name, int salary)
	{
		this.name = name;
		this.salary = salary;
	}
	
//	for Displaying..
	void display()
	{
		System.out.println(name);
		System.out.println(salary);
	}

	public static void main(String[] args) {
		
//		Calls the Constructor..
		Employee emp = new Employee("Rahul", 2200);
		emp.display();

	}

}

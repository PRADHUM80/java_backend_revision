package com.kodewala.constructor.this5;

public class Calculator {
	
	void add()
	{
		System.out.println("Add Methods...");
		int a = 10;
		int b = 20;
		
		int sum = a + b;
		System.out.println("Sum : " + sum);
		
	}

	void display()
	{
		this.add();
		System.out.println("Displaying....");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calculator c = new Calculator();
		c.add();
		c.display();
		

	}

}

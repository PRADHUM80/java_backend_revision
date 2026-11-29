package com.kodewala.constructor.this5;

public class Car 
{
	void model()
	{
		System.out.println("TATA CAR MODEL");
	}
	
	void transport()
	{
		this.model();
	}
	
	public static void main(String[] args) {
		Car obj = new Car();
		obj.model();
		obj.transport();
	}
}

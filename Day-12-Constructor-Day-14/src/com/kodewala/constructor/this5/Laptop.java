package com.kodewala.constructor.this5;

public class Laptop 
{
	void company()
	{
		System.out.println("Dell Laptop...");
	}
	void dell() {
		this.company();
	}
	
	public static void main(String[] args) {
		Laptop pc = new Laptop();
		pc.dell();
		pc.company();
	}
}

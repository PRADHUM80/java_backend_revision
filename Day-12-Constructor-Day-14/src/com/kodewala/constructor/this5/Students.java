package com.kodewala.constructor.this5;

public class Students 
{
	String name;
	
	Students()
	{
		this("Pradhum");
		System.out.println("Default ");
	}

	Students (String name)
	{
		this.name = name;
		System.out.println("Name: " + name);
	}
	
	public static void main(String[] args) {
		Students s  = new Students();
	}
}

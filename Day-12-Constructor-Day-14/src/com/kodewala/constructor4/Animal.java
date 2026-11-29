package com.kodewala.constructor4;

public class Animal 
{
	void sound()
	{
		System.out.println("Animal makes a Sound .");
	}
}

class Dog extends Animal
{
	@Override
	void sound()
	{
		System.out.println("Dog Barks....");
	}
	
	void display()
	{
		super.sound();  // Calls The Parent Class MEthods.........
		sound(); // Calls The Class Methods.............
	}
}

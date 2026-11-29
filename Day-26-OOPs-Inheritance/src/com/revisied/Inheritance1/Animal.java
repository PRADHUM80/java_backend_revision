package com.revisied.Inheritance1;

// Parent Class..
class Dog 
{
//	Methods.....
	void sound()
	{
		System.out.println("Dog BArking..........");
	}
}

//Child Class extends Parent class..
class Puppy extends Dog
{
//	Methods
	@Override
	void sound()
	{
		super.sound(); // Parent class ke Run krta hai.....
		System.out.println("Puppy is Barking.............");
	}
}



public class Animal {

	public static void main(String[] args) 
	{
		
//		Puppy class ka Object. P reference ...
		Puppy p = new Puppy();
//		calling the Methods...
		p.sound();

	}

}

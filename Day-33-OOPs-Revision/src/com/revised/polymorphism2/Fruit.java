package com.revised.polymorphism2;

public class Fruit 
{
	public void sweetFruits()
	{
		System.out.println("This Fruits was Sweet..");
	}
}

class Mango extends Fruit
{
	@Override
	public void sweetFruits()
	{
		System.out.println("This Fruits was Sweet.. -> Mango");
	}
}

class Apple extends Fruit
{
	@Override
	public void sweetFruits()
	{
		System.out.println("This Fruits was Sweet.. -> Apple");
	}
}
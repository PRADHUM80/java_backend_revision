package com.kodewala.constructor.Super6;

public class Animal3 
{
	Animal3()
	{
		System.out.println("Animal Constructor...");
	}
}

class Monkey extends Animal3
{
	Monkey()
	{
		super();
		System.out.println("Monkey is nughty Animal...");
	}
}

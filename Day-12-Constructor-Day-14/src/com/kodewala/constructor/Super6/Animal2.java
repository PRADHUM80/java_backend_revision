package com.kodewala.constructor.Super6;

public class Animal2 
{
	void sound()
	{
		System.out.println("Animal makes a Sound..");
	}
}

class Dogs extends Animal2
{
	@Override
	void sound()
	{
		System.out.println("Dogs barks ...");
	}
	
	void display()
	{
		super.sound();
		sound();
	}
}

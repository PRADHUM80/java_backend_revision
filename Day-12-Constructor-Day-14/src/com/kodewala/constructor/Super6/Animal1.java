package com.kodewala.constructor.Super6;

public class Animal1 
{
	void sound()
	{
		System.out.println("Animal Make Sound!!!!!");
	}
}


class Cat extends Animal1
{
	void sound()
	{
		System.out.println("Cat Mew!!!!!!");
	}
	
	void display()
	{
		super.sound(); 
		sound();
	}
}
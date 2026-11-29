package com.kodewala.constructor.Super6;

public class Animal 
{
	String name = "Animal";
}

class Dog extends Animal
{
	String name = "Dog";


 void display()
 {
	System.out.println(name); // Current class variables,
	System.out.println(super.name); //Parent Class..
 }
}



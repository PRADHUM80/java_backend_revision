package com.kodewala.constructor.this5;

public class EmplyConstructor 
{
	public EmplyConstructor() 
	{
		this(20, "Pradhum");
//		this("Pradhum"); Exception in thread "main" java.lang.Error: Unresolved compilation problems: 
//		The constructor EmplyConstructor(int) is undefined
//		The Java feature 'Flexible Constructor Bodies' is only available with source level 25 and above
		System.out.println("Constructor with no args..");
	}
	
	EmplyConstructor(int age, String name)
	{
		System.out.println("Age : " + age);
		System.out.println("Name : " + name);
	}
	
	public static void main(String[] args) 
	{
		EmplyConstructor emp = new EmplyConstructor();
	}
}

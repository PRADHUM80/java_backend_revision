package com.kodewala.constructor4;

public class Employee 
{
	 Employee() 
	 {
		 this(20);
		 System.out.println("No args......");
	 }
	 
	 Employee(int age)
	 {
		 System.out.println("Age : " + age);
	 }
}

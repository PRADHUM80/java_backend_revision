package com.revisied.oops.Encapsulation3;

public class Person 
{
	private int age;
	
	public void setAge(int age)
	{
		if(age > 1 && age < 125)
		{
			this.age = age;
		}
		else
		{
			System.out.println("Invalid ages must not update the existing age");
		}
	}
	
	
	public int getAge()
	{
		return age;
	}
}

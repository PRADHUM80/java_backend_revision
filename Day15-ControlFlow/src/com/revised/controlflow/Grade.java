package com.revised.controlflow;

public class Grade 
{
	public int calculateGrade(int marks)
	{
		if(marks >= 90)
		{
			System.out.println("Grade A");
		}
		else if(marks >= 80 && marks <= 89)
		{
			System.out.println("Grade B");
		}
		else if(marks >= 70 && marks <= 79)
		{
			System.out.println("Grade C");
		}
		else if(marks >= 60 && marks <= 69)
		{
			System.out.println("Grade D");
		}
		else if(marks >= 40 && marks <= 59)
		{
			System.out.println("Grade E");
		}
		else
		{
			System.out.println("Grade F Or Fail...");
		}
		return marks;
	}
}

package com.revised.scanner;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		int age = 1;
		
		System.out.println("Enter The Age : ");
		if(sc.hasNextInt())
		{
			age = sc.nextInt();
		}
		else
		{
			System.err.println("Enter the age in Numberformate.");
		}
		
		System.out.println("Age is : " + age);

	}

}

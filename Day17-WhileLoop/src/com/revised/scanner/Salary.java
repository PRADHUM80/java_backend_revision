package com.revised.scanner;

import java.util.Scanner;

public class Salary {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int salary = 0;
		
		System.out.println("Enter Salary : ");
		if(sc.hasNextInt())
		{
			salary = sc.nextInt();
		}
		else
			{
				System.err.println("Enter the salary is correct form : ");
			}
		System.out.println("Salary is  : " + salary);
		
		
	}

}

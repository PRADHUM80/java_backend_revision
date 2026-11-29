package com.revised.dowhileloop;

import java.util.Scanner;



public class Zero {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		
		int num;
		
		do
		{
			System.out.println("Enter a number");
			num = sc.nextInt();
		}
		while(num != 0);
		System.out.println("Program End");

	}

}

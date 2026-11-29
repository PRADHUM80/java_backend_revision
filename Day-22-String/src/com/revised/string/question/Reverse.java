package com.revised.string.question;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name = sc.nextLine();
		
//		using for loop 
		for(int i = name.length() - 1; i >=0 ; i--)
		{
			System.out.print( name.charAt(i));
		}
		
		
		
	}

}

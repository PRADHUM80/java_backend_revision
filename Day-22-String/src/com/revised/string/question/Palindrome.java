package com.revised.string.question;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Input : ");
		String input  = sc.nextLine();
		
		StringBuilder sb = new StringBuilder(input);
		sb.reverse();
		
		if(input.equals(sb.toString()))
		{
			System.out.println("Palindrome : ");
		}
		else
		{
			System.out.println("Not Palindrome : ");
		}
	}

}

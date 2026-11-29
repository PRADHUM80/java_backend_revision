package com.revisied.string.builder;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter name");
		String str = sc.nextLine();
		
//		stringbuilder obj..
		StringBuilder sb = new StringBuilder(str);
//		reverse...
		sb.reverse();
		
//		convert Stringbuilder to String
		String reversed = sb.toString();
		
		
//		checks ....
		if(str.equals(reversed))
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not Palindrome");
		}
	}		
}
package com.revised.string.question;

import java.util.Scanner;

public class ConvertCase {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Input");
		String input = sc.nextLine();
		
		System.out.println(input.toLowerCase());
		System.out.println(input.toUpperCase());
	}

}

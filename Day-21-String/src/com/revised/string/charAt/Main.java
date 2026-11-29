package com.revised.string.charAt;

import java.util.Scanner;

public class Main {

	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name = sc.nextLine();
		
		System.out.println(name.charAt(0));
		System.out.println(name.charAt(12));
		System.out.println(name.charAt(8));

	}

}

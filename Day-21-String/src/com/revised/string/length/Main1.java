package com.revised.string.length;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name : ");
		String name = sc.nextLine();
		
		System.out.println(name.length()); 
		/*
		 * length() count is White Space..
		 * ex- Pradhum Kumar  = 13
		 * 
		 * Enter Name : Pradhum_Kumar = 13
		 * 
		 * 
		 */

	}

}

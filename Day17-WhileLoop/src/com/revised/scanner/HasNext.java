package com.revised.scanner;

import java.util.Scanner;

public class HasNext {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int price = 0;
		
		System.out.println("Enter The Price : ");
//		before reading the integer, you are going to make sure that user supply an int .
		
		if(sc.hasNext())
		{
			price = sc.nextInt();
		}
		else
		{
			System.out.println("Enter the Price in right formate..");
		}
		
		System.out.println("Price is : " + price);
		sc.close();

	}

}

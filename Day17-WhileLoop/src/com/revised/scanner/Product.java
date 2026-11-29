package com.revised.scanner;

import java.util.Scanner;

public class Product {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		int product = 0;
		
		System.out.println("Enter The Prodcut : ");
		if(sc.hasNext())
		{
			product = sc.nextInt();
		}
		else
		{
			System.out.println("Dont use word in Quantity..");
		}
		System.out.println("Product is : " + product);

	}

}

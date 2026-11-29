package com.revised.scanner;

import java.util.Scanner;

public class ScannerClass 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in); // Creates Connections With Console..
		
		System.out.println("Enter The Name : " );
		String name = sc.nextLine();
		
		System.out.println("Enter The Product Price : ");
		int price = sc.nextInt();
		
		sc.nextLine(); // Consume the extra char......
		
		System.out.println("Enter The DeliveryAddress : ");
		String add = sc.nextLine();
		
		
		System.out.println("Name is : " + name);
		System.out.println("Product Price is : " + price);
		System.out.println("Delivery Address is : " + add);

	}

}

package com.revised.switchcase;

import java.util.Scanner;

public class Ecom {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Amount : ");
		int amount = sc.nextInt();
//		
//		System.out.println("Enter Percentage : ");
//		int per = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter Customer Type :");
		String customerType = sc.nextLine();
		
		Ecom e = new Ecom();
		
		e.discountApply(customerType, amount);
	

	}
	
	public void discountApply(String customerType, int amount)
	{
		
		if(amount <= 1000)
		{
			System.out.println("Minimum purchase should be above 1000.");
			return;
		}
		
		double discount = 0;
		
		switch(customerType)
		{
		
		case "Gold" :
			discount = amount * 20 / 100.0;
			break;
			
		case "Silver" :
			discount = amount * 10 / 100.0;
			break;
			
		case "Regular" :
			discount = amount * 5 / 100.0;
			break;
			
			default :
				System.out.println("Invalid customer type..");
		}
		
		if(discount > 2500)
		{
			discount = 2500;
		}
		
		System.out.println("Customer Type : " + customerType);
		System.out.println("Amount : " + amount);
		System.out.println("Discount : " + discount);
		System.out.println("final Amount : " + (amount - discount));
	}
	
	

}

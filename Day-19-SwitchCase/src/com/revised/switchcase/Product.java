package com.revised.switchcase;

import java.util.Scanner;

public class Product {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter  amount " );
		int amount = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter Customer Type ");
		String customerType = sc.nextLine();
		
		Product p = new Product();
		
		p.discountApply(amount, customerType);
		
		
		

	}
	
	public void discountApply(int amount, String customerType)
	{
		if(amount <= 1500)
		{
			System.out.println("Minimum Amount Purchase should be above 1500");
			return;
		}
		
		double discount = 0;
		
		switch(customerType)
		{
		case "Platinum" :
			discount = amount * 25 / 100.0;
			break;
			
		case "Gold" :
			discount = amount * 15 / 100.0;
			break;
			
		case "Silver" :
			discount = amount * 5 / 100.0;
			break;
			
			default :
				System.out.println("Invaild customer Type .....");	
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

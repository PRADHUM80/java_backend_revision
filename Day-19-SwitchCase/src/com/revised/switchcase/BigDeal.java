package com.revised.switchcase;

import java.util.Scanner;

public class BigDeal {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Amount : ");
		int amount = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter Model ");
		String model = sc.nextLine();
		
		BigDeal bbd = new BigDeal();
		
		bbd.electronicItems(amount, model);
		
		
		
		

	}
	
	public void electronicItems(int amount, String model)
	{
		if(amount <= 30000)
		{
			System.out.println("Minimum Discount ");
			return;
		}
		
		double discount = 0;
		
		switch(model)
		{
		case "Iphone18" :
			discount = amount * 30 / 100.0;
			break;
			
		case "Iphone17" :
			discount = amount * 20 / 100.0;
			break;
			
		case "Iphone16" :
			discount = amount * 10 / 100.0;
			break;
			
			default :
				System.out.println("Invalied Items..");
				break;
		}
		
		if(discount > 80000)
		{
			discount = 80000;
		}
		
		System.out.println("AMount : " + amount);
		System.out.println("Model : " + model);
		System.out.println("Discount : " + discount);
		System.out.println("Final Price : " + (amount - discount));
			
	}

}

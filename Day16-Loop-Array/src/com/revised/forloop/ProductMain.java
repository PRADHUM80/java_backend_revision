package com.revised.forloop;

public class ProductMain
{

	public static void main(String[] args)
	{
		
		Product details1 = new Product("I Phone18",120000, 20);
		Product details2 = new Product("I Phone17",90000, 10);
		Product details3 = new Product("I Phone16",70000, 8);
		Product details4 = new Product("I Phone15",60000, 6);
		Product details5 = new Product("I Phone14",50000, 5);
		
		Product pr[] = new Product[5];
		
		pr[0] = details1;
		pr[1] = details2;
		pr[2] = details3;
		pr[3] = details4;
		pr[4] = details5;
		
		int lowStockCount = 0;
		
		for(int i = 0; i < pr.length; i++)
		{
			if(pr[i].productQuantity < 10)
			{
				System.out.println("Low Stocks Quantity : "  + pr[i].productName);
				System.out.println("Stocks : " + pr[i].productQuantity);
				System.out.println("-----------------------------------------------------------------");
				lowStockCount++;
				
			}
			
			if(pr[i].productPrice > 60000)
			{
				System.out.println("...................................................................");
				System.out.println("ProductName : " + pr[i].productName);
				System.out.println("ProductPrice : " + pr[i].productPrice);
			}
			
			

			
		}
		System.out.println("Low Stock : " + lowStockCount);

	}

}

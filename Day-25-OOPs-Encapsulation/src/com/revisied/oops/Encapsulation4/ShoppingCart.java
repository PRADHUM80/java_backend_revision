package com.revisied.oops.Encapsulation4;

public class ShoppingCart 
{

//	inital price  = 0
	private double totalAmount = 0;
	
//	Add items using an addItem() method.
	public void setAddItems(double price)
	{
		if(price > 0)
		{
			totalAmount = totalAmount  + price;
			
			System.out.println("Item added Successfully >>");
		}
		else
		{
			System.out.println("Invailed Item Price..");
		}
	}
	
	public double getTotalAmount()
	{
		return totalAmount;
	}
}

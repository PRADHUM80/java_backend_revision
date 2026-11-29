package com.revisied.oops.Encapsulation3;

public class ProductPrice 
{
	private double price;

//	constructor
	public ProductPrice(double price) 
	{
		if(price > 0)
		{
			this.price = price;
		}
	}
	
//	Setter
	
	public void setPrice(double price)
	{
		if(price > 0)
		{
			this.price = price;
		}
		else
		{
			System.out.println("Invailed Price..");
		}
	}
	
//	Getter
	
	public double getPrice()
	{
		return price;
	}
	

	
}

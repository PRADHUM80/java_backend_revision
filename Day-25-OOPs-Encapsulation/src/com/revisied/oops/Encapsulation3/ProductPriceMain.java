package com.revisied.oops.Encapsulation3;

public class ProductPriceMain {

	public static void main(String[] args) 
	{
		
		ProductPrice pp = new ProductPrice(500);
		
		pp.setPrice(-100);
		
		System.out.println("Product Price : " + pp.getPrice());

	}

}

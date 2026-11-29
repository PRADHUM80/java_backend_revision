package com.revisied.Inheritance2;

/*
 *  Product class Extends .. Product.
 *  print Product with electronics Classs
 *  
 */
public class ElectronicProduct extends Product 
{
//	data..
	boolean isWarranty;
	int warrantyInYears;
	
//	Constructor..
	public ElectronicProduct(String productName, String description, int quantity, String status, boolean isWarranty,
			int warrantyInYears) 
	{
		super(productName, description, quantity, status);
		
		this.isWarranty = isWarranty;
		this.warrantyInYears = warrantyInYears;
	}
	
	
//	Methods...
	public void viewElectronicProductDetails()
	{
		
//		Product class ka code Reuse here..
		System.out.println(productName);
		System.out.println(description);
		System.out.println(quantity);
		System.out.println(status);
		
//		Electronic Products.. Here
		System.out.println(isWarranty);
		System.out.println(warrantyInYears);
		
	}
	
	
	
}

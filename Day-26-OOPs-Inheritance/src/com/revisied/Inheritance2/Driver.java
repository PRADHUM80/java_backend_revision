package com.revisied.Inheritance2;

public class Driver {

	public static void main(String[] args) 
	{
	
//		Printing Products Details...
		Product p = new Product("Iphone 18", "This Phone was Good", 15, "In - Stock");
		
		p.viewProductDetails();
		
//		Printing Electronic Details...
		ElectronicProduct ep = new ElectronicProduct("Iphone 18", "This Phone was Good", 15, "In - Stock",true, 1);
		
		ep.viewElectronicProductDetails();
		
//		Clothing
		
		ClothingProduct cp = new ClothingProduct("Shirt", "Red Color", 10, "In-Stock", "Cotton", 400);
		cp.veiwClothingProductDetails();

	}

}

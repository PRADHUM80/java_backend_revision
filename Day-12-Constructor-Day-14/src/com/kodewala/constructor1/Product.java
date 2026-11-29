package com.kodewala.constructor1;

public class Product {
	
	String name;
	int price;
	String description;
	int quantity;
	
	

	 Product(String name, int price, String description, int quantity) {
		
		this.name = name;
		this.price = price;
		this.description = description;
		this.quantity = quantity;
		

		
	}



	  Product(String name, String description) {
		
		this.name = name;
		this.description = description;
	 }
	  
	  
	  Product()
	  {
		  System.out.println("no attributes....");
	  }

	 


	

}

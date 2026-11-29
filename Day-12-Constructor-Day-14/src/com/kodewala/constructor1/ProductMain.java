package com.kodewala.constructor1;

public class ProductMain {

	public static void main(String[] args) {
		
		Product p1 = new Product("I Phone18", 214000, "I phone is Good", 01);
		System.out.println("Product Name : " + p1.name + " ," + "Product Price: " + p1.price + " ," + "Product Desc: " + p1.description + " ," + "Product Qantity: " + p1.quantity);
		
		
		Product p2 = new Product("I PhoneDeo" , "floadable Phone");
		System.out.println("Product Name : " + p2.name + " ," + "Product Description : " + p2.description);
		
		Product p3 = new Product();
		System.out.println("Product Name : " +  " ," + "Product Price: " + p3.name + " " + p3.price + " " + p3.description + " " + p3.quantity);

	}

}

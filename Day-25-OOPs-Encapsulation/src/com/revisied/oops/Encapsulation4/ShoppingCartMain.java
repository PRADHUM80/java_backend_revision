package com.revisied.oops.Encapsulation4;

public class ShoppingCartMain {

	public static void main(String[] args) 
	{
		ShoppingCart cart = new ShoppingCart();
		
//		items Added Here..
		cart.setAddItems(200);
		cart.setAddItems(300);
		cart.setAddItems(150);
		
		System.out.println("Total Amount : " + cart.getTotalAmount());
		
		
	}

}

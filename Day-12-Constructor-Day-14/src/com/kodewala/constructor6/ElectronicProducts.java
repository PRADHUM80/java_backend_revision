package com.kodewala.constructor6;

public class ElectronicProducts extends Product
{
	int warranty;

	public ElectronicProducts(String name, int price, String productId, int warranty) {
		super(name, price, productId);
		this.warranty = warranty;
	
	}
	
	
}


package com.kodewala.constructor6;

public class Drive {

	public static void main(String[] args) {
		
		ElectronicProducts ep = new ElectronicProducts("Iphone", 117000, "iphone18", 01);
		
		System.out.println(ep.name);
		System.out.println(ep.price);
		System.out.println(ep.productId);
		System.out.println(ep.warranty);
	}

}

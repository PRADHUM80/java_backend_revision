package com.kodewala.constructor1;

public class Car {
	
	String model;
	String color;
	String company;
	int price;
	
	Car(String model, String color, String company, int price) {
		
		this.model = model;
		this.color = color;
		this.company = company;
		this.price = price;
	}

	Car(String model, String company) {
		this.model = model;
		this.company = company;
	}

	 Car(String company, int price) {
		this.company = company;
		this.price = price;
	}
	
	
	
	
	

}

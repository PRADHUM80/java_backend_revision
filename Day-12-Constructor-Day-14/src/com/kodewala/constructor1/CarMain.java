package com.kodewala.constructor1;

public class CarMain {

	public static void main(String[] args) {
		
		Car c1 = new Car("Vli2026", "white", "tata", 80000);
		System.out.println(c1.model + " " + c1.color + " " + c1.company + " " + c1.price);
		
		
		Car c2 = new Car("zxi2026" , "TATA");
		System.out.println(c2.model + " " + c2.company);
		
		Car c3 = new Car("TATA", 12220);
		System.out.println(c3.model + " " + c3.price);
	
		

	}

}

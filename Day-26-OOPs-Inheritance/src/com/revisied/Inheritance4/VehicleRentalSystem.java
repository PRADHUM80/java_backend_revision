package com.revisied.Inheritance4;

class Vehicle
{
	String brand;

	public Vehicle(String brand) 
	{
		this.brand = brand;
	}
}

class Car extends Vehicle
{
	int seats;

	public Car(String brand, int seats) 
	{
		super(brand);
		this.seats = seats;
	}
}

class RentalCar extends Car
{
	int rentPrice;



	public RentalCar(String brand, int seats, int rentPrice) {
		super(brand, seats);
		this.rentPrice = rentPrice;
	}


	public int calculateRent(int days)
	{
		return rentPrice * days;
	}
	
	
	public void veiwDetails(int days)
	{
		System.out.println("Brand : " + brand);
		System.out.println("Seats : " + seats);
		System.out.println("Rent Per Day : " + rentPrice);
		System.out.println("Total Rent Pay for : " + days + "Days : "  + calculateRent(days));
	}
}



public class VehicleRentalSystem {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		RentalCar car = new RentalCar("Toyta", 7, 2000);
		
//		System.out.println(car.calculateRent(5));
		car.veiwDetails(5);

	}

}

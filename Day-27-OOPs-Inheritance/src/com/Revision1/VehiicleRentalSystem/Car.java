package com.Revision1.VehiicleRentalSystem;

public class Car extends Vehicle
{
	private int seat;

	public Car(String vehicleNumber, String brand, double rentPrice, int seat) 
	{
		super(vehicleNumber, brand, rentPrice);
		this.seat = seat;
	}
	
	public void displayCarDetails() 
	{
        displayDetails();
        System.out.println("Seats: " + seat);
    }
}

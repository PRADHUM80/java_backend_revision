package com.Revision1.VehiicleRentalSystem;

public class Truck extends Vehicle
{
	private double loadCapacity;

	public Truck(String vehicleNumber, String brand, double rentPrice, double loadCapacity) 
	{
		super(vehicleNumber, brand, rentPrice);
		this.loadCapacity = loadCapacity;
	}
	
	public void displayTruckDetails() 
	{
        displayDetails();
        System.out.println("Load Capacity: " + loadCapacity + " Tons");
    }
}

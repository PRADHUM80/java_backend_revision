package com.Revision1.VehiicleRentalSystem;

public class Bike extends Vehicle
{
	private boolean helmetAvailable;

	public Bike(String vehicleNumber, String brand, double rentPrice, boolean helmetAvailable) 
	{
		super(vehicleNumber, brand, rentPrice);
		this.helmetAvailable = helmetAvailable;
	}
	
//	Display Bike Details
	public void displayBikeDetails()
	{
        displayDetails();
        System.out.println("Helmet Available: " + helmetAvailable);
    }
}

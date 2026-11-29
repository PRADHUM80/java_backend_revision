package com.Revision1.VehiicleRentalSystem;
/**
 * Inhritance is a MEchinsm in Java One Class Acqurie Property from Another Class.
 * Parent class Property Acquire the Child Class.
 * Extends --> Keywords
 * Types-->
 * . Single Inheritance --> One PArent One Child.
 * . Multilevel Inheritance --> GrandPranet --> Parent --> cHild.
 * . Hierarchical Inheritance --> One Parent Multiple Childeren.
 * 
 * 
 * Constructors Are Not Inherited.
 * Constructors can call Parent Constructor USing Super().
 * final --> canot be Extends. cannot be Overriden.
 * 
 * Advantages --
 * Code Reuseability.
 * 
 * DisAdvantages --
 * Tight Couple
 * Heavy Loading of All the PArent Class.
 * 
 * 
 */
public class Vehicle 
{
	private String vehicleNumber;
    private String brand;
    private double rentPrice;
    
    
	public Vehicle(String vehicleNumber, String brand, double rentPrice)
	{
		this.vehicleNumber = vehicleNumber;
		this.brand = brand;
		this.rentPrice = rentPrice;
	}
	
	public void displayDetails() 
	{
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Brand: " + brand);
        System.out.println("Rent Price: " + rentPrice);
    }

	public void startVehicle() 
	{
        System.out.println("Vehicle Started...");
    }

    public double calculateRent(int days) 
    {
        return rentPrice * days;
    }
    
}

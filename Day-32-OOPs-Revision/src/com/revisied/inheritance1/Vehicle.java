package com.revisied.inheritance1;

public class Vehicle 
{
	public void start() 
	{
        System.out.println("Vehicle starts");
    }

    public void stop() 
    {
        System.out.println("Vehicle stops");
    }
}

class Car extends Vehicle
{
	 public void turnOnAC() 
	 {
	    System.out.println("Car AC is ON");
	 }
}

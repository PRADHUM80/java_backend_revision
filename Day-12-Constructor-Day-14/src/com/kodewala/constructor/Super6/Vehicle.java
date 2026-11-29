package com.kodewala.constructor.Super6;


public class Vehicle 
{
	void start()
	{
		System.out.println("Vehicle is Starting....");
	}
}

class Cars extends Vehicle
{
	void drive()
	{
		System.out.println("Car is Driving.....");
	}
	
	void display()
	{
		drive();
		super.start();
	}
}

package com.revised.controlflow;

public class MakeMyTripMain {

	public static void main(String[] args) 
	{
	MakeMyTrip  trip = new MakeMyTrip();
	String plan = trip.goDiscount("BLR", "GOA", 8000);
	System.out.println(plan);

	}

}

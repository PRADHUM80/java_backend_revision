package com.revised.polymorphism5;

public class FlightMain {

	public static void main(String[] args) 
	{
		FlightManage flightmanage = new FlightManage();
		
//		user#1
		AirIndia air = new AirIndia();
		flightmanage.manage(air);
		
//		user#2
		Akasha aka = new Akasha();
		flightmanage.manage(aka);
		
//		user#3
		SpiceJet spy = new SpiceJet();
		flightmanage.manage(spy);

	}

}

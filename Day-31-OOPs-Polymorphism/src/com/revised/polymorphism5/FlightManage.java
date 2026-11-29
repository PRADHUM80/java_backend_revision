package com.revised.polymorphism5;

public class FlightManage 
{
	public void manage(Flight flight)
	{
//		Here Achieve PolymorPhism..
		/**
		 * 1. Flight flight = new AirIndia();
		 * 2. Flight flight  = new Akasha();
		 * 3. Flight flight = new SpiceJet();
		 * 
		 * using flight Object..
		 * 
		 * 
		 */
		
		flight.bookTicket(); // PolymorPhism....
		
		
	}
}

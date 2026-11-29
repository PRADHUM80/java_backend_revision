package com.revised.polymorphism2.task;

public class Booking 
{
	public void bookSeat(Passenger pass)
	{
//		Passenger pass = new Passenger(); shwing error..
		
//		Passenger pass = new SlipperClass() ; // here Error is Showing..
		
		pass.bookSeat(); // Polymorphism  // Passenegr pass = new SlipperClass();
		// // Runtime Polymorphism
	  
	}
}

package com.revised.polymorphism2.task;

public class BookingSystem {

	public static void main(String[] args) 
	{
		Booking book =  new Booking();
		
//		1st User.
		
		GeneralClass g = new GeneralClass();
		book.bookSeat(g);
		
//		2nd
		
		SlipperClass sl = new SlipperClass();
		book.bookSeat(sl);
		
//		3rd
		
		ThirdAC ac3 = new ThirdAC();
		book.bookSeat(ac3);
		
//		4th
		
		SecondAc ac2 = new SecondAc();
		book.bookSeat(ac2);
		
//		5th
		
		FirstAc ac1 = new FirstAc();
		book.bookSeat(ac1);

	}

}

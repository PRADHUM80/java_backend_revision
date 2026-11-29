package com.revised.controlflow;

public class BookingMain {

	public static void main(String[] args) {
		
		Booking book =  new Booking();
		String pnr = book.doBooking("BLR", "Goa", 6);
		System.out.println(pnr);

	}

}

package com.revised.controlflow;
/**
 * this class is responsible for accepting booking from user...
 */



public class Booking 
{
//	create a methods
//	more than 6 people is not allwed for 1 pnr..
	String doBooking(String from , String to, int noOfPass)
	{
		String pnr = null;
		if(noOfPass > 6) // if true then only below code gets executed..
		{
//			Do not allow for Booking...
			System.err.println("As Per IRCTC Policy Only 6 passenger allow for 1 pnr ");
		}
//		if Above Condition is false then execute or continue...
		else
		{
			pnr = "67009876454";
			System.out.println("Confirm Booking Pnr : " + pnr);
			System.out.println("Status :   confirmd");
			System.out.println("Seat no : B1 7");
					
		}
		return pnr;
	}
}

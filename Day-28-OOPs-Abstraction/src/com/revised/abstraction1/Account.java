package com.revised.abstraction1;



public class Account 
{
// Responsible for OpenAccount...
// RBI --> one PAN can should not have more than 5 account.
	
//	Public Method is Used For --> Only this functionality is exposed to outside classes..
	public boolean openAccount(String name, String address, String pan) // abstract..
	{
		connectWithDB();
		vaildateNameAndAddress(name, address);
		vaildatePan(pan);
		findAccountByPanCard(pan);
		createUserId();
		notifyUser();
		return true;
		
		
	}
	
//	Core Functionality...
	private boolean vaildateNameAndAddress(String name, String address)
	{
		System.out.println("Account. vaildateNameAndAddress().. Valiaditing Name And Address");
		return true;
	}
	
//	Core Functionality...
	private boolean vaildatePan(String pan)
	{
		System.out.println("Account.validatePan()..... ValidatingPan...");
		return true;
	}
	
//	Core Functionality...
	private void connectWithDB()
	{
		System.out.println("Account.connectWithDB().... DB connection..");
	}
	
//	Core Functionality...
	private String createUserId()
	{
		System.out.println("Account.createUserId()...  creating userId..");
		return "some ..UserId ";
	}
	
//	Core Functionality...
	private void notifyUser()
	{
		System.out.println("Account. notifyUser()... sending notificationToUser...");
	}
	
//	Core Functionality..
	private int findAccountByPanCard(String pan)
	{
		System.out.println("Account.findAccountByPanCard()... finding total accounts");
		return 3;
	}
}

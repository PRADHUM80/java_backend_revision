package com.revised.polymorphism3;

public class EMail extends Notification
{
	@Override
	public void sendNotification()
	{
		System.out.println("Notification was Send ... Email");
	}
	
	public void sendMail()
	{
		System.out.println("Sending a Mail..");
	}
}

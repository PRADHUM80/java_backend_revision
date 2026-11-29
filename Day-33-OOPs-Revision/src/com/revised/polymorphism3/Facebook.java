package com.revised.polymorphism3;

public class Facebook extends Notification
{
	@Override
	public void sendNotification()
	{
		System.out.println("Notification was Send ...FaceBook");
	}
	
	public void sendMessage()
	{
		System.out.println("Sending a Message..");
	}
}

package com.kodewala.constructor2;

public class NotificationService {
	
	public void sendNotification(String _type)
	{
		if(_type.equalsIgnoreCase("sms"))
		{
			sendSMS();
		}
		else if(_type.equalsIgnoreCase("email"))
		{
			sendEmail();
		}
		else
		{
			sendWhatsApp();
		}
	}

	private  void sendSMS()
	{
		System.out.println("Notification.sendSMS() START");
		// Logic
		System.out.println("Notification.sendSMS() END");
	}
	
	private void sendEmail()
	{
		System.out.println("Notification.sendEmail() START");
//		logic
		System.out.println("Notification.sendEmail() END");	
	}
	
	private void sendWhatsApp() 
	{
		System.out.println("Notification.sendWhatsApp() START");
//		Logic
		System.out.println("Notification.sendWhatsApp() END");	
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		NotificationService obj = new NotificationService();
		obj.sendNotification("email");

	}

}

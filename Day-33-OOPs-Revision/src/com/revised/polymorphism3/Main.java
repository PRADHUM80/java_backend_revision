package com.revised.polymorphism3;

public class Main {

	public static void main(String[] args) {
		
		Process pro = new Process();
		pro.notificationProcess(new EMail());
		
		pro.notificationProcess(new Facebook());
		
		pro.notificationProcess(new Phonepay());
		
		EMail e = new EMail();
		e.sendMail();
		
		Facebook fb = new Facebook();
		fb.sendMessage();
		
	}
}

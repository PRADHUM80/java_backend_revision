package com.revised.overloading1;

public class Client {

	public static void main(String[] args) 
	{
		
		Login log = new Login();
		
		Login.doLogin("Kumar@123gmail.com");

		log.doLogin("Pradhum@123",  "ghgcgk");
		
		log.doLogin("8084267802", 6443);
		
	}

}

package com.revised.override3;

public class NetflixMain {

	public static void main(String[] args) 
	{
		Netflix n = new Netflix();
		
		n.signUp("Pradhum@123", "Pk@123");
		
		Login log = new Login();
		
		log.signUp("Ankit@123", "Ak@123");
	}

}

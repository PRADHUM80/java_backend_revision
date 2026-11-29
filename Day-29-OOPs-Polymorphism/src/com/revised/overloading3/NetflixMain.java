package com.revised.overloading3;

public class NetflixMain {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		Netflix log = new Netflix("Prka", "8080");
		
		log.signUp("798765653432");
		
		log.signUp("08967659867543", 5550);
		
		log.signUp("ghljkhgf", "jhgf");
		
	}

}

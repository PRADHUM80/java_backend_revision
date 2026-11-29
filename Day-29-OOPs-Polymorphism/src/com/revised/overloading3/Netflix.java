package com.revised.overloading3;

public class Netflix 
{
	String userName;
	String pass;
	public Netflix(String userName, String pass) {
		super();
		this.userName = userName;
		this.pass = pass;
	}
	
	public String signUp(String userName, String pass)
	{
		System.out.println("Netflix.. Login.. signUp(String userName, String pass)");
		return "Some String";
	}
	
	public String signUp(String mobile)
	{
		System.out.println("Login SuccessFul..  --> Mobile");
		return "Login";
		
	}
	
	public void signUp(String mobileNo, int otp)
	{
		System.out.println("Login Via OTP");
	}
}

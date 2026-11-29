package com.revised.overloading2;

/*
 * Overloading -->
 * same MethodName --> But Different Parameter.
 */


public class Hotstar 
{
	String mobileNo;
	int otp;
	
//	Constructor do not have ReturnType..
	public Hotstar(String mobileNo, int otp) 
	{
		this.mobileNo = mobileNo;
		this.otp = otp;
	}
	
//	Method1.
	
	public void doLogin(String mobile, int otp)
	{
		System.out.println("Login Successfull!!!.. . doLogin(String mobile, int otp) " + mobile + " " + otp);
	}
	
//	Method2.
	
	public void doLogin(String email, String pass)
	{
		System.out.println("Login Successfull !! ... doLogin(String email, String pass) " + email + " " + pass);
	}
	
//	Method3.
	
	public void doLogin(String userName, String userPass, int otp)
	{
		System.out.println("Login Successfull !!.. doLogin (String userName, String userPass, int otp)" + userName + " " + userPass + " " + otp);
	}
	
	
}

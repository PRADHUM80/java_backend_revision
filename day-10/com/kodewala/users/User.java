// Package...

package com.kodewala.users;
// import account class then use showAccountInfo here..
// if class is in different package , we need to import it before using.
import com.kodewala.accounts.Account;
class User
{
	public static void main(String args[])
	{
		System.out.println("User.Main()");
		
		//using account class which is in different PAckage....
		Account acc = new Account();
		acc.showAccountInfo();
	}
}
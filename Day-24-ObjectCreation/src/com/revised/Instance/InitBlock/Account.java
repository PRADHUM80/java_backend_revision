package com.revised.Instance.InitBlock;

class AccountMgmt
{

	public AccountMgmt() {
		
		System.out.println("AccountMgmt. AccountMgmt().....");
	}
	
}



public class Account extends AccountMgmt
{
	
//	Static Block here..
	static
	{
		System.out.println("Account SBI: ");
	}
	String accountNumber;
	
//	Instance Init Block -- > This will get executed Whenever Object is Created.
	
	{
		System.out.println("Account IIB ");
	}

	public Account(String accountNumber) {
		
//		
		super(); // 1st Line
//		Call to init block --> IIB --> 2nd Line.
//		Like How many Objects are Created Then Print Same Many Times Instance Init Block..
		System.out.println("Account(String accountNumber)");
		this.accountNumber = accountNumber;
	}
	
	
}

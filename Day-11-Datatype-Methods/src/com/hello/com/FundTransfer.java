package com.hello.com;

public class FundTransfer {
	
	public void transfer(String fromAccount, String toAccount, double amount)
	{
		if(amount > 0)
		{
			System.out.println("Transferred INR :" + amount + " from " + fromAccount + " to " + toAccount);
		}
		else
		{
			System.out.println("Inssufficient Balance...");
		}
	}

	public static void main(String[] args) {
		
		int amount = Integer.parseInt(args[0]);
		String fromAccount = args[1];
		String toAccount = args[2];
		
//		Creating a object..
		FundTransfer obj = new FundTransfer();
		
//		calling The Function...
		obj.transfer(toAccount, fromAccount, amount);
		
		

	}

}

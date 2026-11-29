package com.revisied.oops.Revision1;

public class FundTransferMain {

	public static void main(String[] args) 
	{
		
		FundTransfer fund = new FundTransfer("Pradhum" , "09876876543", 4567.0);
		
		fund.getAccHolderName();
		fund.getAccNo();
		fund.getBalance();
		
		System.out.println("Account Holder Name : --> " + fund.getAccHolderName());
		
		System.out.println("Account Number ----> " + fund.getAccNo());
		
		System.out.println("Balance --->>>" + fund.getBalance());

	}

}

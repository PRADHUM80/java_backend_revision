package com.revisied.oops.Encapsulation0;

public class FundTransferMain {

	public static void main(String[] args) 
	{
		FundTransfer fund = new FundTransfer("PRADHUM", "09089900", 30000);
		
		fund.transferFund(5000);
		
		System.out.println(fund.getAccountHolderName());
		System.out.println(fund.getAccountNumber());
		System.out.println(fund.getBalance());

	}

}

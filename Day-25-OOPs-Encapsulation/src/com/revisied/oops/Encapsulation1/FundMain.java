package com.revisied.oops.Encapsulation1;

public class FundMain {

	public static void main(String[] args) {
		
		FundTransfer fund = new FundTransfer("Pradhum", "SBI000987654", 1000);
		
		
		fund.doCredit(500);
		
		
//		System.out.println(fund.getAccountHolderName());
//		System.out.println(fund.getAccountNumber());
//		System.out.println(fund.getBalance());
//		System.out.println(fund.getAmount());
		
		System.out.println(fund.getFund());
		
		fund.doDebit(200);
		
		System.out.println(fund.getFund());
		

	}

}

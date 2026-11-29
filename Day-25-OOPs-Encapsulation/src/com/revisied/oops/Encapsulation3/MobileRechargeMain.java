package com.revisied.oops.Encapsulation3;

public class MobileRechargeMain {

	public static void main(String[] args) 
	{
	
		MobileRecharge mobile = new MobileRecharge();
		
		mobile.recharge(349);
		
		System.out.println(mobile.getRecharge());

	}

}

	package com.revisied.encapsulation1;

public class MobileRecharge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MobileAccount m = new MobileAccount("987654323456", 20);
		
		m.doRecharge(349);
		m.makeCall(50);
		
		System.out.println(m.getBalance());

	}

}

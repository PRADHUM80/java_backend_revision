package com.revisied.inheritance1;

public class AmountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Amount a = new Amount();
		a.doTransaction(500);
		
		SavingAccount s = new SavingAccount();
		s.doTransaction(700);
		
		CurrentAccount c = new CurrentAccount();
		c.doTransaction(700);

	}

}

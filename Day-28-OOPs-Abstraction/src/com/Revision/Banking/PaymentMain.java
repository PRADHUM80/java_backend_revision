package com.Revision.Banking;

public class PaymentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Payment p1 = new UpiPayment("Pradhum", 4000.0, "roneyyble");
		
		Payment p2 = new CreditCardPayment("Ankit", 5000.0, "1234567");
		
		Payment p3 = new DebitCard("Shawaj", 8000.0, "987655432");
		
		System.out.println("---- UPI PAYMENT ----");

        p1.showDetails();
        p1.pay();

        System.out.println("\n---- CREDIT CARD PAYMENT ----");

        p2.showDetails();
        p2.pay();

        System.out.println("\n---- DEBIT CARD PAYMENT ----");

        p3.showDetails();
        p3.pay();

	}

}

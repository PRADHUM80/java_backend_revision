package com.revisied.inheritance;

public class DeliveryPartnerMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		DeliveryPartner del = new DeliveryPartner();
		
		del.doDelivery();
		
		Ekart e = new Ekart();
		e.doDelivery();
		
		XpreesBee xp = new XpreesBee();
		xp.doDelivery();

	}

}

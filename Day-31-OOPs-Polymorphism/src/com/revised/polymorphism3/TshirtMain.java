package com.revised.polymorphism3;

public class TshirtMain {

	public static void main(String[] args) 
	{
		
//		 
		TshirtQuality tshirt = new TshirtQuality();
		
//      upcasting...Polymorphism..
//		user#1
		Addidas addi = new Addidas();
		tshirt.tshirtBrand(addi);
		
//		user#2
		Nike nike = new Nike();
		tshirt.tshirtBrand(nike);
		
//		user#3
		Puma puma = new Puma();
		tshirt.tshirtBrand(puma);
		
//		user#4
		Tshirt t = new Tshirt();
		tshirt.tshirtBrand(t);
	}

}

package com.revised.polymorphism2;

public class FruitMain {

	public static void main(String[] args) 
	{
		
		Fruit fr = new Fruit();
		fr.sweetFruits(); // Compile Runtime..
		
//		Parent Class Object in Child Class --> UpCasting...
		Fruit fr1 = new Mango();
		fr1.sweetFruits();
		Fruit fr2 = new Apple();
		fr2.sweetFruits();
		
//		Child Class Object in Parent Class --> DownCasting
		Fruit fr3 = new Mango();
		Mango m  = (Mango) fr3;
		m.sweetFruits();
		
	}

}

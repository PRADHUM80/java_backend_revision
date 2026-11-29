package com.revised.polymorphism4;

public class Main {

	public static void main(String[] args)
	{
		
		Process p = new Process();
		
		p.doOrder(new Briyani());
		
		p.doOrder(new Pizza());
		

	}

}

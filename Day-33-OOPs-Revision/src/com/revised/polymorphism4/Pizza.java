package com.revised.polymorphism4;

public class Pizza extends FoodOrder
{
	@Override
	public void orderFood()
	{
		System.out.println("Ordering a food --> Pizza");
	}
}

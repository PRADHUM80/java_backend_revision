package com.revised.abstraction.task;

public class Main 
{

	public static void main(String[] args) 
	{
		OrderService orderService = new OrderService();
		
		// The caller only knows about placeOrder(), not the internal steps
        orderService.placeOrder("ITEM_101", 2);

	}

}

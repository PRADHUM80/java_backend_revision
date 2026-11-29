package com.kodewala.constructor.this5;

public class Bus 
{
	Bus()
	{
		this.startBus();
	}

	void startBus()
	{
		System.out.println("Bus is Started...");
	}

	public static void main(String[] args) {
		
		Bus b = new Bus();
		b.startBus();
	}
}

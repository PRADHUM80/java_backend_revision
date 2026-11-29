package com.Revision1.VehiicleRentalSystem;

public class VehicleMain 
{
	public static void main(String[] args)
	{
		Car car = new Car("OD02AB1234", "BMW", 2000, 4);
		
		Bike bike = new Bike("BR03R3619", "Passion PRo", 800, true);
		
		Truck truck = new Truck("OD06XY9876", "TATA", 5000, 10);
		
		System.out.println("----- CAR DETAILS -----");
        car.displayCarDetails();
        System.out.println("Rent for 3 Days: " + car.calculateRent(3));
        
        System.out.println("---------BIKE DETAILS----------");
        bike.displayBikeDetails();
        System.out.println("Rent for 4 days: " + bike.calculateRent(4));
        
        System.out.println("---------TRUCK DETAILS--------");
        truck.displayDetails();
        System.out.println("Rent for 5 days : " + truck.calculateRent(5));

	}

}

package com.revised.controlflow;

import java.util.Scanner;

public class TravelMain {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter From : " );
		String from = sc.nextLine();
		
		System.out.println("Enter To : ");
		String to = sc.nextLine();
		
		System.out.println("Enter Budget : ");
		int budget = sc.nextInt();
		
		Travel tr = new Travel();
		String res = tr.goTravel(from, to, budget);
//		System.out.println("Plan is SuccessFully : " + res);
		sc.close();
		

	}

}

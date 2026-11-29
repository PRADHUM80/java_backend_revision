package com.revised.forloop;

import java.util.Scanner;

public class Driver {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
//		taking the size..
		System.out.println("Enter the size of : ");
		int n = sc.nextInt();
		
		
		 // Consume leftover Enter
        sc.nextLine();

        // Create String array
        String[] cities = new String[n];
        
//        taking all cities in one line.
        String input = sc.nextLine();
        cities = input.split(" ");
		
		System.out.println("Enter the city Name : ");
		for(int i = 0; i < cities.length; i++)
		{
			cities[i] = sc.nextLine(); 
		}
		
//		print the value..
		for(int i = 0; i < cities.length; i++)
		{
			if(cities[i].startsWith("S"))
			{
				System.out.println("City name Start with s : " + cities[i]);
			}
		}

	}

}

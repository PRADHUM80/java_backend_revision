package com.revised.scanner;

import java.util.Scanner;

public class LargestNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
	    System.out.println("Enter array size:");
	    int size = sc.nextInt();
		
        int[] numbers = new int[size];

        // Taking input
        System.out.println("Enter " + size + " numbers:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = sc.nextInt();
        }

        // Assume first element is largest
        int largest = numbers[0];

        // Compare remaining elements
        for (int i = 1; i < numbers.length; i++) {

            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        System.out.println("Largest element = " + largest);

        sc.close();
		
	}

}

package com.revised.whileloop;

import java.util.Scanner;

public class LargestDigits {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Number : ");
		int num = sc.nextInt();
		
		int largest = 0;
		
		while(num != 0)
		{
			int digit = num % 10 ;
			
			if(digit  > largest)
			{
				largest = digit;
			}

			num = num /10; // Remove The Last Digits......
		}
		
		System.out.println("Largest digit is : " + largest);
	}

}

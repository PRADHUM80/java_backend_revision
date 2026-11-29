package com.revised.whileloop;

import java.util.Scanner;

public class ReversedNumber {

	public static void main(String[] args) 
	{
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number : ");
		int num = sc.nextInt();
		
		int reverse = 0;
		
		while(num != 0)
		{
			int digit = num % 10;
			
			reverse = reverse * 10 + digit;
			
			num = num / 10;
		}
		
		System.out.println("Reversed Number : " + reverse);
		
	}

}

/**
 * Step 1.......
 * 	num = 12345
	digit = 12345 % 10 = 5
	reverse = 0 * 10 + 5 = 5
	num = 12345 / 10 = 1234
    
Step 2:    
    num = 1234
	digit = 4
	reverse = 5 * 10 + 4    = 54
	num = 123
	
Step 3: 
	num = 123
	digit = 3
	reverse = 54 * 10 + 3 = 543
	num = 12
	
Step 4:
	num = 12
	digit = 2
	reverse = 543 * 10 + 2 = 5432
	
Step 5:
	num = 1
	digit = 1
	reverse = 5432 * 10 + 1 = 54321    
    
    
 */

















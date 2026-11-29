package com.revised.dowhileloop;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter a Number : ");
		int num = sc.nextInt();
		
		int reverse = 0;
		
		do
		{
			
			int digits = num % 10;
			reverse = reverse * 10 + digits;
			num = num / 10;
			
		} while(num != 0);
		System.out.println(reverse);

	}

}

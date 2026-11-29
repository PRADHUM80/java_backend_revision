package com.revised.dowhileloop;

import java.util.Scanner;

public class CountPositiveNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		int count = 0;
		
		do
		{
			System.out.println("Enter a number");
			num = sc.nextInt();
			
			if(num > 0)
			{
				count++;
			}
		} while(num != 0);
		System.out.println("Positive Number : " +  count);

	}

}

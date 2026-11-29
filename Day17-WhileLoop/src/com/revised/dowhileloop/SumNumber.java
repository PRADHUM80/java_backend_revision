package com.revised.dowhileloop;

import java.util.Scanner;

public class SumNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
		int num = 1;
		int sum = 0;
		
		do
		{
			sum = sum +num;
			num++;
		}
		while(num <= 10);
		
		System.out.println("Sum : " + sum);

	}

}

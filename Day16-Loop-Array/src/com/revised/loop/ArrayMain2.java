package com.revised.loop;

import java.util.Scanner;

public class ArrayMain2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter The Size of Array :");
		int size = sc.nextInt();
		
		int array[] = new int[size];
		
		System.out.println("Enter The Elements : ");
		for(int i = 0; i < array.length; i++)
		{
			 array[i] = sc.nextInt();
		}
		
		System.out.println("Print The Values: ");
		for(int i = 0; i < array.length ; i++)
		{
			System.out.println(array[i]);
		}

	}

}

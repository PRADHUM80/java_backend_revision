package com.revisied.ArrayList3;

import java.util.ArrayList;

public class SecondLargestNumber {

	public static void main(String[] args) 
	{
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(50);
		list.add(60);
		list.add(90);
		list.add(80);
		
//		Integer.MIN_VALUE to initialize both variables.
		int largest = Integer.MIN_VALUE;
		int secondLargest = Integer.MIN_VALUE;
		
		for(int num : list)
		{
			if(num > largest)
			{
				secondLargest = largest;
				largest = num;
			}
			else if(num > secondLargest && num != largest)
			{
				secondLargest = num;
			}
		}
		
		System.out.println("Largest Number: " + largest);
        System.out.println("Second Largest Number: " + secondLargest);

	}
	
//	Time Complexity: O(n).
//  Space Complexity: O(1).

}

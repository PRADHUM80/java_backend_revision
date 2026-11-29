package com.kodewala.methods;

public class EvenOdd {
	
	static int checkEvenOdd(int number)
	{
		if(number % 2 == 0)
		{
			System.out.println("Even");
			return number;
		}
		else
		{
			System.out.println("Odd");
			 return number;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int res = checkEvenOdd(73);


	}

}

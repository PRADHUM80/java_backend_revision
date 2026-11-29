package com.kodewala.methods;

public class Vote {

	static int checkEligibleVote(int age)
	{
		if(age >= 18)
		{
			System.out.println("Eligible ");
		}
		else
		{
			System.out.println("Not Eligible ");
		}
		return age;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	int age = checkEligibleVote(15);
	

	}

}

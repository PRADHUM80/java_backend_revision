package com.revised.forloop;

import java.util.Scanner;

public class SbiBankMain 
{
	public static void main(String[] args) 
	{
	
		SbiBank details1 =  new SbiBank("Pradhum", 65000.40, "546164894654");
		SbiBank details2 = new SbiBank("Anshu", 5000.0, "654684864");
		SbiBank details3 = new SbiBank("Neha", 1000.00, "646846486946");
		SbiBank details4 = new SbiBank("Sherya", 800.00, "654684864");
		SbiBank details5 = new SbiBank("Shawaj", 5555.00, "646548416354");
		
		
		SbiBank cus[] = new SbiBank[5];
		cus[0] = details1;
		cus[1] = details2;
		cus[2] = details3;
		cus[3] = details4;
		cus[4] = details5;
		
		for(int i =0 ; i < cus.length; i++)
		{
			if(cus[i].balance < 2000)
			{
				System.out.println("Name : " + cus[i].name);
				System.out.println("Balance : " + cus[i].balance);
			}
		}
	
		
		
	}
}

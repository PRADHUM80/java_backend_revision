package com.revised.forloop;

public class RatingMain 
{

	public static void main(String[] args)
	{
		
		Rating give1 = new Rating("Ankit", 01, 40000, 5);
		Rating give2 = new Rating("Akash", 02, 20000, 2);
		Rating give3 = new Rating("Ankit", 03, 30000, 3);
		Rating give4 = new Rating("Pinku", 04, 50000, 4);
		Rating give5 = new Rating("Anupam", 05, 25000, 3);
		Rating give6 = new Rating("Antu", 06, 20000, 5);
		
		Rating show[] = new Rating[6];
		
		show[0] = give1;
		show[1] = give2;
		show[2] = give3;
		show[3] = give4;
		show[4] = give5;
		show[5] = give6;
		
		for(int i = 0; i <show.length; i++)
		{
			if(show[i].performanceRating > 4)
			{
				System.out.println("Task1 : Rating above 4..");
				System.out.println("Name : " + show[i].empName);
				System.out.println("Salary : " + show[i].empSalary);
				System.out.println("Rating : " + show[i].performanceRating);
			}
			
			if(show[i].empSalary < 30000 && show[i].performanceRating > 3)
			{
				System.out.println("Name : " + show[i].empName);
				System.out.println("Id : " + show[i].empId);
				System.out.println("Salary : " + show[i].empSalary);
				System.out.println("Rating : " + show[i].performanceRating);
			}
			
		}

	}

}

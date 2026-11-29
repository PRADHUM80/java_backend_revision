package com.revised.forloop;

public class City 
{

	public static void main(String[] args)
	{
		
		String cities[] = new String[7];
		
//		store an elements...
		cities[0] = "Bangalore";
		cities[1] = "Chennai";
		cities[2] = "SriNagar";
		cities[3] = "Delhi";
		cities[4] = "Bhubaneswr";
		cities[5] = "Surat";
		cities[6] = "Shimla";
		
		
//		for loop...
		for(int i = 0; i < cities.length; i++)
		{
			
//			checking Starting from s letters..
			if(cities[i].startsWith("S"))
			{
				System.out.println("City name Starting with s : " + cities[i]);
			}
			
			
//			for checking equal
//			if(cities[i].equals("Bhubaneswr"))
//			{
//				System.out.println("Print is equal citiy name : " + cities[i]);
//			}
		}
		

	}

}

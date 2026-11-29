package com.revised.string;

public class Driver {

	public static void main(String[] args) 
	{
		
		//Create a String Object........
		
//		String literal "Pradhum"......
		String firstName = "Pradhum"; // Obj created in SCP --> FirstName's Address  --> xyz123.
//									  object with content "Pradhum" already created.
		String lastName = "Pradhum";
//		And LastNAme will Refers to Exsiting Object.
//		so, lastName is also pointing to address --> xyz123.
		
		
		
		/*
		 * 
		 * 1. Same object create is many 1k .. no problem...
		 * 2. String is pincode bcz int is processing can change and modify ...
		 * 3. 90% objects are String .......
		 * 4. equal methods comapre the Reference....
		 * 
		 * here heap memory is featching address , address is sme and object same so Createing One Objects here..
		 */
		
		
		System.out.println(firstName == lastName); // == comapre two values..
	}

}



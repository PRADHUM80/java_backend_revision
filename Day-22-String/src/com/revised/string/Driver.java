package com.revised.string;

public class Driver {

	public static void main(String[] args) 
	{
		
		String s1 = "This  " + "is from " + " Kodewala Academy Bangalore"; // here object is 1
		

// 		String s1 =  "This is Form Kodewala Academy Bangalore";
		
		System.out.println(s1);
		
		
		String s2 = "Pradhum";  //SCP	
		String s3 = " Kumar"; // SCP
		
		String s4 = s2 + s3; // HEAP ---> String();
		System.out.println(s4); 
		
		String s5 = "Pradhum Kumar";
		System.out.println(s5.equals(s4));// true
		System.out.println(s5 == s4);// false
		System.out.println(s5 == s4.intern());  // True
		System.out.println(s5.toUpperCase());
		// Intern HEAP to SCP Copy uske baad HEAP mein uska Refference nhe hota.....

	}

}

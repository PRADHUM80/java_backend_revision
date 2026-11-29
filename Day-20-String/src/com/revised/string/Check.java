package com.revised.string;

public class Check {

	public static void main(String[] args) 
	{
	
		String s1 = "Pradhum";
		
/*
 * 
 * so  s1 = "Pradhum" iska Address --> abc123
 * 
 * s2 = "Kumar"  obj is not sme and address will different ---> xyz123.
 * 
 * 
 * because object is difference and address is differrence...........
 * 
 * so s1 == s2 false..........
 */
		
		String s2 = "Kumar";
		
		System.out.println(s1 == s2);

	}

}

package com.revised.string;

public class Drive 
{

	public static void main(String[] args) 
	{
		
		String s1 = "Pradhum"; // SCP --> 123qwe
		String s2 = new String("Kumar");  // One Object is SCP + and AnotherOne is in HEAP --> 321ewq
		
		System.out.println(s1 == s2);  // 123qwe == 321ewq ---> false.
		
		
		String s3 = new String("Pradhum");
		String s4 = new String("Pradhum"); 
		System.out.println(s3 == s4); // false Bcz Different Address so it is false. and creating a another objects..
		
//		
		
		System.out.println(s3.equals(s4)); // True Bcz check the contents are same && CASE-SenSitive...  
		
		
		String s5 = "Pradhum";
		String s6 = new String("Pradhum");
		System.out.println(s5 == s6);  // false.....
		
		System.out.println(s5.equals(s6)); // True.........
		
//		ctrl + shift + f

	}

}

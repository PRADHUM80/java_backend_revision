package com.revised.equal;

public class CheckEqual {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		String s1 = "Pradhum";
		String s2 = "Pradhum";
		System.out.println(s1.equals(s2)); // True
		System.out.println(s1 == s2);//True.
		/*
		 * s1 → "Pradhum"       ← SCP
		   s2 → "Pradhum"       ← Heap
		   
		   There are two different objects, but both contain: True.
		 */
		
		String s3 = "Pradhum";
		String s4 = "Kumar";
		System.out.println(s3.equals(s4)); //false
		System.out.println(s3 == s4); //false
/*
 * == checks whether both references point to the same object.
 * Both Strings are stored in the String Constant Pool:
 * String Constant Pool

┌───────────────┐
│  "Pradhum"    │ ← s3
└───────────────┘

┌───────────────┐
│  "Kumar"      │ ← s4
└───────────────┘

s3 points to one String object.
s4 points to another String object.
 */
		
		String s5 = new String("Pradhum");
		String s6 = new String("Pradhum");
		System.out.println(s5 == s6); //false
		System.out.println(s5.equals(s6)); //true
		/*
		 * a new String object is created in Heap. s5
		 * Heap
┌──────────────┐
│  "Pradhum"   │ ← s5
└──────────────┘
				Again, new creates another new object
				Heap

┌──────────────┐
│  "Pradhum"   │ ← s5
└──────────────┘

┌──────────────┐
│  "Pradhum"   │ ← s6
└──────────────┘

				
				s5 → Object 1
				s6 → Object 2
				
				But both objects contain: "Pradhum".

		 */
	}

}

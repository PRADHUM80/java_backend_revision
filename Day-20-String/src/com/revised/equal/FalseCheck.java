package com.revised.equal;

public class FalseCheck {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub

		
		String s1 = "Pradhum";
		String s2 = "Kumar";
		
		System.out.println(s1 == s2); // false
		/*
		 * --> == checks whether both references point to the same object.
		 * s1 → "Pradhum"
		 * s2 → "Kumar"
		 * 
		 * They point to different objects.
		 * 
		 */
		System.out.println(s1.equals(s2)); // false
		/*
		 * .equals() checks the String content.
		 */
		
		String s3 = new String("Pradhum");
		String s4 = new String("Kumar");
		System.out.println(s3 == s4);
		/*
		 * Because of new, separate String objects are created in the Heap.
		 * Heap

┌──────────────┐
│  "Pradhum"   │ ← s3
└──────────────┘

┌──────────────┐
│  "Kumar"     │ ← s4
└──────────────┘

	
		s3 → Object 1
		s4 → Object 2
		Different objects.
		 */
		System.out.println(s3.equals(s4)); // false...
		/*
		 * .equals() checks the content:
		 * "Pradhum" vs "Kumar"
		 * Different content. 
		 */
		
	}

}

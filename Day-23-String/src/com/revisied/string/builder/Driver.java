package com.revisied.string.builder;

public class Driver {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("Pradhum");
		/*
		 * String Builder is a Object.
		 * it is Mutable.
		 * cannot thread safe.
		 * fast.
		 * 
		 * 3 object is created total....
		 */
		
		/*
		 * STRINGBUFFER..
		 * SLOW.
		 * THREAD SAFE.
		 */
		
//		sb.append(" Kumar");
//		System.out.println(sb); // Pradhum Kumar
//		
//		sb.reverse();
//		System.out.println(sb);
		
		for(int i =1; i <= 10; i++)
		{
			sb.append(" Kumar");
		}
		System.out.println(sb);
		
		

	}

}

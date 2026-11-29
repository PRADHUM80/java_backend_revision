package com.revised.string.concat;

public class Main4 {

	public static void main(String[] args) {

		String s1 = new String("Pradhum ");
		String s2 = new String(" Kumar");
		String s4 = new String("Pradhum ");
		
		String s3 = new String(s1 + s2);
		System.out.println(s3);
		
		System.out.println(s1 == s4); // false bcz heap address is diff..

	}

}

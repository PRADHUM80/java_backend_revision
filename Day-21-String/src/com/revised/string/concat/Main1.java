package com.revised.string.concat;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Pradhum"; // SCP
//		in case i want to change s

		String s2 = s.concat(" Kumar");
// trying to change the object.
// Object is created in HEAP with Content Pradhum Kumar..

		System.out.println(s2);
	}

}

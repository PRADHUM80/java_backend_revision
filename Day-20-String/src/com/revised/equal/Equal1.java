package com.revised.equal;

public class Equal1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	String s1 = new String("KodeWala");
	
	String s2 = new String("KodeWala");
	
	System.out.println(s1.equals(s2)); // True..
	/*
	 * s1 store in heap Object1
	 * s2 store in heap Object2
	 * 
	 * But  Content/ Value Are Same...
	 * so its Ture..
	 */
	
	System.out.println(s1 == s2); // False...

	}

}

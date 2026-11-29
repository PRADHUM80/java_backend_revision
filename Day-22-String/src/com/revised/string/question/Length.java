package com.revised.string.question;

public class Length {

	public static void main(String[] args)
	{
		
		String name = "Pradhum";
		
		System.out.println(name.length());
		
		StringBuilder sb = new StringBuilder(name);
		System.out.println(sb.length());

	}

}

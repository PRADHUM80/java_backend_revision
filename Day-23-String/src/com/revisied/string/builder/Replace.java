package com.revisied.string.builder;

public class Replace {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder(" I Love Python");
		sb.replace(7, 14, " Java");
		System.out.println(sb);

	}

}

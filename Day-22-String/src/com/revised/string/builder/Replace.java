package com.revised.string.builder;

public class Replace {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("Pradhum");
		sb.replace(1, 6, "R");
		System.out.println(sb);
	}

}

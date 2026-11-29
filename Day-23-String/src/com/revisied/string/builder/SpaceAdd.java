package com.revisied.string.builder;

public class SpaceAdd {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("HelloWorld");
		sb.insert(5, " ");
		System.out.println(sb);

	}

}

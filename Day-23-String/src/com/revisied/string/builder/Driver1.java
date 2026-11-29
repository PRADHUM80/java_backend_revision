package com.revisied.string.builder;

public class Driver1 {

	public static void main(String[] args) {
	
		QueryGenerator obj = new QueryGenerator();
		
		StringBuilder res = obj.generateQuery(13000, "Akash");
		System.out.println(res);

	}

}

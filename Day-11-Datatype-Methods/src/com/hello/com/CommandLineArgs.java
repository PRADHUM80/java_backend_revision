package com.hello.com;

public class CommandLineArgs {

	public static void main(String[] args) {
		
		String name = args[0];
		String location = args[1];
		int age = Integer.parseInt(args[2]);
		
		System.out.println("Enter Name : " + name);
		System.out.println("Enter Your Location: " + location);
		System.out.println("Enter your Age : " + age);
		
	}

}

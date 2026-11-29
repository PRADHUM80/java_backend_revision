package com.kodewala.constructor;

public class CommandLine {

	String name;
	int age;
	
	 CommandLine(String name, int age) {
		 this.name = name;
		 this.age = age;
		 
		 System.out.println("Name : " + name);
		 System.out.println("Age : " + age);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String name = args[0];
		int age = Integer.parseInt(args[1]);
		
		CommandLine obj = new CommandLine(name, age);

	}

}

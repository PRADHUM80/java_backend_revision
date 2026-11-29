package com.hello.com;

import java.util.Scanner;

public class Hello {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Hello Welcome To Eclipse IDE !!!!");

		int amount = 3000;
		System.out.println("Amount : " + amount);
		
		Hello.doSomeThings();
		
		Scanner sc =  new Scanner(System.in);
		System.out.println("Enter Name : ");
		String name = sc.nextLine();
		System.out.println("My name is : " + name);
		
		String nme = args[0];
		
	}
	
	public static void doSomeThings()
	{
		System.out.println("doSomeThing . Start");
	}

}

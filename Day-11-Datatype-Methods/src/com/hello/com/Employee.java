package com.hello.com;

public class Employee {

	public static void main(String[] args) {
		String ename = args[0];
		String area = args[1];
		int salary = Integer.parseInt(args[2]);
		
		System.out.println("Employee Name : " + ename);
		System.out.println("Area : " + area);
		System.out.println("Salary : " + salary);
		

	}

}

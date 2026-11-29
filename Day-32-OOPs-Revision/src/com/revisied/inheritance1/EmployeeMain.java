package com.revisied.inheritance1;

public class EmployeeMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee emp = new Employee();
		System.out.println("Salary : " + emp.calculateSalary());
		
//		Upcasting..
		Employee dev = new Developer();
		System.out.println("Salary : " + dev.calculateSalary());

	}

}

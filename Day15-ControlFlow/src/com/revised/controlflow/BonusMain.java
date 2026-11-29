package com.revised.controlflow;

import java.util.Scanner;



public class BonusMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println( "Enter Salary : ");
		int salary = sc.nextInt();
		
		System.out.println("Enter Experience : ");
		int experience = sc.nextInt();
		
		sc.nextLine(); // consume Enter..
		
		System.out.println("Enter Performance : ");
		String performance = sc.nextLine();
		
		Bonus b = new Bonus();
		b.calculateBonous(salary, experience, performance);
		

	}

}

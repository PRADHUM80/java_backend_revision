package com.revised.controlflow;

import java.util.Scanner;

public class GradeMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Marks : ...");
		int marks = sc.nextInt();
		
		Grade g = new Grade();
		g.calculateGrade(marks);

	}

}

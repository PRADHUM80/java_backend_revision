package com.revised.controlflow;

import java.util.Scanner;

public class MarksMain {

	public static void main(String[] args) 
	{
		Scanner sc  = new Scanner(System.in);
		System.out.println("Enetr c : ");
		int c = sc.nextInt();
		
		System.out.println("Eneter Java : ");
		int java = sc.nextInt();
		
		System.out.println("Enter Py: ");
		int py = sc.nextInt();
		
		Marks m = new Marks();
		double percentage = m.markPercentage(c, java, py);
		System.out.println("Percentage : " + percentage + "%");

	}

}

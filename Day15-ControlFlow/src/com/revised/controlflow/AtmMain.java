package com.revised.controlflow;

import java.util.Scanner;

public class AtmMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Balance :");
		int balance = sc.nextInt();
		
		System.out.println("Enter Amount : ");
		int amount = sc.nextInt();
		
		Atm a = new Atm();
		a.withdraw(balance, amount);

	}

}

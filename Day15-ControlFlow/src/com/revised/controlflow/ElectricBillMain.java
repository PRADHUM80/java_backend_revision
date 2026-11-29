package com.revised.controlflow;

import java.util.Scanner;

public class ElectricBillMain {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Units : ");
		int units = sc.nextInt();
		
		ElectricBill bill = new ElectricBill();
		int total = bill.calculateBill(units);

	}

}

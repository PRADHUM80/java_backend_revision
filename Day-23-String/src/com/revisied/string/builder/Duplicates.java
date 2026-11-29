package com.revisied.string.builder;

import java.util.Scanner;

public class Duplicates {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Here ...");
		String str = sc.nextLine();
		
		StringBuilder sb = new StringBuilder();
		
		for(int i = 0; i < str.length(); i++)
		{
			char ch = str.charAt(i);
			
			if(sb.indexOf(String.valueOf(ch)) == -1)
			{
				sb.append(ch);
			}
		}

		System.out.println("Original String : " + str);
		System.out.println("After Removing :  " + sb);
		sc.close();
	}

}

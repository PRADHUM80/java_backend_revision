package com.revised.string.question;

import java.util.Scanner;

public class CountCharacters {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter character : ");
		String character = sc.nextLine();
		
		System.out.println("Enter Target : ");
		char target = sc.next().charAt(0);
		
		
		int count = 0;
		
		for(int i = 0; i < character.length(); i++)
		{
			if(character.charAt(i) == target)
			{
				count++;
			}
		}
		
		System.out.println("Character " + target + " occurs " + count + " times");

	}

}

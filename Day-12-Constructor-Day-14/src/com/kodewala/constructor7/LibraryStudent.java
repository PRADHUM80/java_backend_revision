package com.kodewala.constructor7;

public class LibraryStudent  extends Library
{
	int totalStudent;
	
	public LibraryStudent(String englishBook, String scienceBook, String computerBook, int totalStudent)
	{
		super(englishBook, scienceBook, computerBook);
		this.totalStudent = totalStudent;
	}
	
	
}

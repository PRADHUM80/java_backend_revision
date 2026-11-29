package com.kodewala.constructor7;

public class LibraryMain {

	public static void main(String[] args) {
		
		LibraryStudent ls = new LibraryStudent("ABC", "Bio", "JAVA", 20);
		System.out.println(ls.englishBook);
		System.out.println(ls.scienceBook);
		System.out.println(ls.computerBook);
		System.out.println(ls.totalStudent);

	}

}

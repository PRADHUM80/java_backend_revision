package com.revisied.encapsulation1;

public class LibraryMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Library l  = new Library(101, "Core Java");
		
		l.displayDetails();
		
		l.issueBook();
		l.issueBook();
		
		l.returnBook();
		l.returnBook();

	}

}

package com.revisied.encapsulation1;

public class Library 
{
 
	private int bookId;
    private String title;
    private boolean issued;
    
	public Library(int bookId, String title) 
	{
		super();
		this.bookId = bookId;
		this.title = title;
		this.issued = false;
	}
	
	 public void issueBook() 
	 {
        if (issued) 
        {
            System.out.println("Book is already issued.");
            return;
        }

        issued = true;
        System.out.println(title + " issued successfully.");
	 }
	 
	 public void returnBook() 
	 {
        if (!issued) 
        {
            System.out.println("Book is not issued.");
            return;
        }

        issued = false;
        System.out.println(title + " returned successfully.");
	 }
	 
	 public void displayDetails() 
	 {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Issued: " + issued);
	 }    
	    
}

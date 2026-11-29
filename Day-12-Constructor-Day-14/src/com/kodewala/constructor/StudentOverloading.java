package com.kodewala.constructor;

public class StudentOverloading {
	
	 StudentOverloading() {
		
		 System.out.println("Constructor 1");
	}
	 
	 StudentOverloading(String name)
	 {
		 System.out.println("Constructor 2");
		 System.out.println("Name is : " + name);
	 }
	 
	 StudentOverloading(String name, int age)
	 {
		 System.out.println("Constructor 3");
		 System.out.println("Name is : " + name);
		 System.out.println("Age is : " + age);
	 }
	 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentOverloading s1  = new StudentOverloading();
		
		StudentOverloading s2 = new StudentOverloading("Pradhum");
		
		StudentOverloading s3 = new StudentOverloading("Sahwaj" , 23);

	}

}

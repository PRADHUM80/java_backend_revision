package com.revisied1;

class Driver
{
	public static void main(String[] args) 
	{
		/**
		 * CREATING A OBJECT..
		 * Student --> Student is Class Name
		 * s --> Reference of Student 
		 * = --> Assign Opertaor
		 * new --> New is Keyword
		 * Student() --> ParaMeter ---> inside paraMeter PAssing The Values => Aarguments.
		 */
		Student s = new Student("Pradhum Kumar", "B.tech", "A", 47);
		
//		Print 
		System.out.println("Student Name : --> " + s.name);
		System.out.println("Student Std : --> " + s.std);
		System.out.println("Student Division : --> " + s.div);
		System.out.println("Student RollNo : --> " + s.roll);
		
		
	}
}


package com.revisied1;

public class Student 
{
	String name;
	String std;
	String div;
	int roll;
	
//	Defalut Constructor --> 
/**
 * Student()
 * {
      Logic Here...
      Diffult ..
 * }
 * 
 * 2. Rules --> 
 * Class Name Same As Constructor  Name.
 * Constructor has not return Type..
 * Constructor has Automatically When Object is Created...
 * Constructor has Manily used to Initialize Object Data...
 * A Class Have Multiple Constructor..
 */
	
	
	public Student(String name, String std, String div, int roll) 
	{
//		This is Reference to ---> Current Object...
		this.name = name;
		this.std = std;
		this.div = div;
		this.roll = roll;
	}
	
	/**
	 *  Why Do You USe Constructor....?
	 *  Initialization: To initialize instance variables.
			1. Automatic execution: Constructor executes automatically when an object is created.
			2. Code reusability: We can initialize multiple objects using the same constructor.
			3. Avoid repeated code: No need to assign values separately.
			4. Object preparation: We can make sure an object starts with the required initial data.
	 */
	
}


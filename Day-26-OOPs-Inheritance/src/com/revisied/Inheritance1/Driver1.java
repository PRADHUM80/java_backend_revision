package com.revisied.Inheritance1;


class Employee
{
	
	String name = "Pradhum";
	String add = "BTM 2nd Stage";
	
//	private use within the class ..
	private String empCode = "KOD123";
	
	public void markIn(String empId)
	{
		System.out.println("Marking in : " + empId);
	}
	

}

//

class Manager extends Employee
{

	public void doSomeThing()
	{
		System.out.println(name);
		System.out.println(add);
		
//		Error Bcz This is a Private
//		System.out.println(empCode);
		
//		why not print empId bcz empId is a Void So ...
		markIn(name);
	}
}

class Driver1
{
	public static void main(String[] args) 
	{
		Manager mg = new Manager();
		
		
		mg.doSomeThing();
	}
}










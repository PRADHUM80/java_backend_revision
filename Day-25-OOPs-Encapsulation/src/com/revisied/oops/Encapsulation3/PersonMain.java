package com.revisied.oops.Encapsulation3;

public class PersonMain {

	public static void main(String[] args) 
	{
		Person p = new Person();
		
		p.setAge(25);
		
		System.out.println(p.getAge());
		
		p.setAge(-5);
//		System.out.println(p.getAge());

	}

}

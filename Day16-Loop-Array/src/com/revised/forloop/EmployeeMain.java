package com.revised.forloop;

public class EmployeeMain 
{

	public static void main(String[] args) 
	{
//		Employee Object...
		Employee details1 = new Employee("Pradhum", 01, 30000);
		Employee details2 = new Employee("Sahwaj", 02, 40000);
		Employee details3 = new Employee("Ankit", 03, 50000);
		Employee details4= new Employee("Rahul", 04, 60000);
		Employee details5= new Employee("Vikash", 05, 70000);
		
		
//		Employee Array is created..
		Employee emp[] = new Employee[5];
		
//		Object stores in array..
		emp[0] = details1;
		emp[1] = details2;
		emp[2] = details3;
		emp[3] = details4;
		emp[4] = details5;
		
//		loop starts .. Print...
		for(int i = 0; i < emp.length; i++)
		{
			if(emp[i].salary > 50000)
			{
				System.out.println("Employee Name : " + emp[i].name);
				System.out.println("Employee Salary : " + emp[i].salary);
			}
		}
		

	}

}

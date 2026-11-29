package com.revisied.oops.Encapsulation4;

public class EmployeeBonusMain 
{

	public static void main(String[] args) 
	{
	
		EmployeeBonus emp = new EmployeeBonus("Pradhum Kumar", 30000.00);
		
		emp.calculateBonus(17598);
		
		System.out.println("Salary : " + emp.getSalary());
		System.out.println("Bonus : " + emp.getBonus());
	}
}

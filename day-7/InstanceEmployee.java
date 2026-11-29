class InstanceEmployee
{
	String empName;
	int empId;
	double salary;
	
	public static void main(String args[])
	{
		InstanceEmployee employee = new InstanceEmployee();
		employee.empId = 01;
		employee.empName="Rahul";
		employee.salary = 30000;
		System.out.println("Employee 1");
		System.out.println("Employee Name : " + employee.empName);
		System.out.println("Employee ID : " + employee.empId);
		System.out.println("Employee Salary : " + employee.salary);
		
		InstanceEmployee employee2 = new InstanceEmployee();
		employee2.empId = 02;
		employee2.empName = "Ankit";
		employee2.salary = 55000;
		
		System.out.println("Employee 2");
		System.out.println("Employee Name : " + employee2.empName);
		System.out.println("Employee Id : " + employee2.empId);
		System.out.println("Employee Salary : " + employee2.salary);
	}
	
}
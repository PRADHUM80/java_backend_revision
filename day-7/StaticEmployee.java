class StaticEmployee
{
	static String companyName = "TCS";
	int empId;
	String empName;
	
	public static void main(String args[])
	{
		
		StaticEmployee emp1 = new StaticEmployee();
		emp1.empId = 01;
		emp1.empName = "Ankit";
		System.out.println("Employee 1");
		System.out.println("ID : " + emp1.empId);
		System.out.println("Name : " + emp1.empName);
		System.out.println("CompanyName : " + companyName);
		
		StaticEmployee emp2 = new StaticEmployee();
		emp2.empId = 02;
		emp2.empName = "Pradhum";
		System.out.println("Employee 2");
		System.out.println("ID : " + emp2.empId);
		System.out.println("Name : " + emp2.empName);
		System.out.println("CompanyName : " + companyName);
	}
	
		
		
}
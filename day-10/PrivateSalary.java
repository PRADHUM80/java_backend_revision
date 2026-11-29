class PrivateSalary
{
	private int salary;
	
	public void displaySalary()
	{
			System.out.println("Salary is : "+ salary);
			//System.out.println("displaySalary is : " + Salary);
		
	}
	
	public static void main(String args[])
	{
		PrivateSalary s = new PrivateSalary();
		int salary = Integer.parseInt(args[0]);
		s.salary = salary;
		s.displaySalary();
	}
}
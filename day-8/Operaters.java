class Operators
{
	public static void main(String args[])
	{
		
		int minAge = 18;  // Assignment Operator.
		
		 //Taking Input From CommandLine Args...
		String name = args[0];
		//Convert userAge String To intger.. 
		int userAge = Integer.parseInt(args[1]); // "22" ---> 22..
		
		System.out.println("Applying DL For : " + name);
		System.out.println("Allowed to Apply for DL : " + (minAge < userAge));
	}
}
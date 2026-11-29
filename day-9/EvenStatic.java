class EvenStatic
{
	static int evenOrOdd(int number)
	{
		if(number % 2 == 0)
		{
			System.out.println("This Number is Even : "  + number);
			return 0;
		
		}
		else
		{
			System.out.println("This Number is Odd : " + number);
			return 1;
		}
	}
	
	public static void main(String args[])
	{
		int number = Integer.parseInt(args[0]);
		EvenStatic.evenOrOdd(number);
	}
}
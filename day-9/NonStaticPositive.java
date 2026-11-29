class NonStaticPositive
{
	public int positiveOrNegative(int num1)
	{
		if(num1 > 0)
		{
			System.out.println("PositiveNumber: " + num1);
			return num1;
		}
		else 
		{
			System.out.println("NegativeNumber: "+ num1);
			return num1;
		}
	}
	
	public static void main(String args[])
	{
		NonStaticPositive num = new NonStaticPositive();
		int num1 = Integer.parseInt(args[0]);
		num.positiveOrNegative(num1);
	}
		
}
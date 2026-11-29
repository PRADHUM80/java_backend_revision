class LargestStatic
{
	static int threeLargest(int num1, int num2, int num3)
	{
		if(num1 > num2 && num2 > num3)
		{
			return num1;
		}
		else if ( num2 > num1 && num2 > num3)
		{
			return num2;
		}
		else
		{
			return num3;
		}
	}
	
	
	public static void main(String args[])
	{
		int num1 = Integer.parseInt(args[0]);
		int num2 = Integer.parseInt(args[1]);
		int num3 = Integer.parseInt(args[2]);
		
		int res = LargestStatic.threeLargest(num1, num2, num3);
		
		System.out.println("Largest Number is : " + res);
	}
}
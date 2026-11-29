class Odd
{
	static int oddNumber(int num, int res)
	{
		if(res != 0)
		{
			System.out.println("This Number Is Odd: " + num);
		}
		else
		{
			System.out.println("This Number is Even :" + num);
		}
		return res;
	
	}
	public static void main(String args[])
	{
		int num = Integer.parseInt(args[0]);
		int res = num % 2;
		Odd.oddNumber(num, res);
	}
}
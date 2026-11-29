class MaximumNumber
{
	static int maxNumber(int a, int b, int res)
	{
		System.out.println("MaximumNumber is : " + res);
		return res;
	}
	
	public static void main(String args[])
	{
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int res;
		if(a > b)
		{
			res = a;
		}
		else
		{
			res = b;
		}
		MaximumNumber.maxNumber(a, b, res);
	}
}
class Positive
{
	static int checkPositive(int num, int res)
	{
		if(res == 1)
		{
			System.out.println("This no is Positive " + num);
		}
		else
		{
			System.out.println("This no is Negative " + num);
		}
		return res;
	
	
	}
	
	public static void main(String args[])
	{
		int num = Integer.parseInt(args[0]);
		int res;
		if(num > 0)
		{
			res = 1;
		}
		else{
			res = 0;
		}
		Positive.checkPositive(num , res);
	}
}
class Add
{
	public static void main(String args[])
	{
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int res = a + b;
		Add.sum(a, b, res);
		
		
	}
	
	static int  sum(int a, int b, int res)
	{
		System.out.println("Sum is : " + res);
		return res;
	}



}
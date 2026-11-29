class PrivateSquare
{
	private int sqare(int n)
	{
		int res = n * n;
		return res;
	}
	
	public static void main(String args[])
	{
		PrivateSquare sq = new PrivateSquare();
		
		int n  = Integer.parseInt(args[0]);
		
		int result = sq.sqare(n);
		
		System.out.println("Square is : " + result);
	}
}
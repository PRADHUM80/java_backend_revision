class NonStaticSquare
{
	public int square(int num, int res)
	{
		System.out.println("Square : " + res);
		return res;
	}
	
	public static void main(String args[])
	{
	
		NonStaticSquare sq = new NonStaticSquare();
		int num = Integer.parseInt(args[0]);
		int res = num * num ;
		sq.square(num , res);
	}
}
		
		
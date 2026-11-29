class NonStaticSi
{
	public int simpleInterest(int p, int r, int t)
	{
		int res = (p * r * t) / 100;
		System.out.println("Simple Interest is : " + res);
		return res;
		
	}
	
	public static void main(String args[])
	{
		NonStaticSi cal = new NonStaticSi();
		int p = Integer.parseInt(args[0]);
		int r = Integer.parseInt(args[1]);
		int t = Integer.parseInt(args[2]);
		
		cal.simpleInterest(p,r,t);
	}
}
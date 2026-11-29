class PublicMaximum
{
	public int findMaximum(int a, int b, int c)
	{
		if(a > b && a >c )
		{
			System.out.println(" Greater is : " + a);
			return a;
		}
		else if(b > a && b > c)
		{
			System.out.println("Greater is : " + b);
			return b;
		}
		else
		{
			System.out.println("Greater is : " + c);
			return c;
		}
		
		
	}
	
	public static void main(String args[])
	{
		PublicMaximum max = new PublicMaximum();
		int a = Integer.parseInt(args[0]);
		int b = Integer.parseInt(args[1]);
		int c = Integer.parseInt(args[2]);
		
		max.findMaximum(a, b, c);
	}
}
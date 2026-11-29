package com.kodewala.methods;

public class Maximum {
	
	static int max(int a, int b)
	{
		if( a >  b)
		{
			System.out.println(a);
			return a;
		}
		else
		{
			System.out.println(b);
			return b;
		}
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int res = max(70, 400);

	}

}
